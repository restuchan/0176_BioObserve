package com.chan.bioobserve.view.komponen

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.chan.bioobserve.modeldata.TitikPeta
import org.osmdroid.config.Configuration
import org.osmdroid.events.MapEventsReceiver
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.BoundingBox
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.MapEventsOverlay
import org.osmdroid.views.overlay.Marker

private fun siapkanOsm(konteks: Context) {
    val app = konteks.applicationContext
    Configuration.getInstance().load(app, app.getSharedPreferences("osmdroid", Context.MODE_PRIVATE))
    Configuration.getInstance().userAgentValue = app.packageName
}

@Composable
private fun rememberMapView(): MapView {
    val konteks = LocalContext.current
    val pemilikSiklus = LocalLifecycleOwner.current
    val peta = remember {
        siapkanOsm(konteks)
        MapView(konteks).apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(true)
            controller.setZoom(5.0)
            controller.setCenter(GeoPoint(-2.5, 118.0))
        }
    }
    DisposableEffect(pemilikSiklus) {
        val pengamat = LifecycleEventObserver { _, peristiwa ->
            when (peristiwa) {
                Lifecycle.Event.ON_RESUME -> peta.onResume()
                Lifecycle.Event.ON_PAUSE -> peta.onPause()
                else -> Unit
            }
        }
        pemilikSiklus.lifecycle.addObserver(pengamat)
        onDispose {
            pemilikSiklus.lifecycle.removeObserver(pengamat)
            peta.onDetach()
        }
    }
    return peta
}

/** Peta OpenStreetMap dengan marker sebaran spesies. */
@Composable
fun PetaOsm(titik: List<TitikPeta>, onMarkerKlik: (TitikPeta) -> Unit, modifier: Modifier = Modifier) {
    val peta = rememberMapView()
    LaunchedEffect(titik) {
        if (titik.size == 1) {
            peta.controller.setZoom(12.0)
            peta.controller.setCenter(GeoPoint(titik[0].latitude, titik[0].longitude))
        } else if (titik.size > 1) {
            val kotak = BoundingBox.fromGeoPoints(titik.map { GeoPoint(it.latitude, it.longitude) })
            peta.post { peta.zoomToBoundingBox(kotak, false, 100) }
        }
    }
    AndroidView(
        factory = { peta },
        modifier = modifier,
        update = { peta ->
            peta.overlays.clear()
            titik.forEach { t ->
                val marker = Marker(peta)
                marker.position = GeoPoint(t.latitude, t.longitude)
                marker.title = t.namaLokal
                marker.setOnMarkerClickListener { _, _ ->
                    onMarkerKlik(t)
                    true
                }
                peta.overlays.add(marker)
            }
            peta.invalidate()
        }
    )
}

/** Peta untuk memilih titik lokasi dengan menyentuh peta; menampilkan satu marker pada titik terpilih. */
@Composable
fun PetaPilihTitik(latitude: Double?, longitude: Double?, onPilih: (Double, Double) -> Unit, modifier: Modifier = Modifier) {
    val peta = rememberMapView()
    LaunchedEffect(latitude, longitude) {
        if (latitude != null && longitude != null) {
            peta.controller.setZoom(14.0)
            peta.controller.setCenter(GeoPoint(latitude, longitude))
        }
    }
    AndroidView(
        factory = { peta },
        modifier = modifier,
        update = { peta ->
            peta.overlays.clear()
            val penerima = object : MapEventsReceiver {
                override fun singleTapConfirmedHelper(p: GeoPoint?): Boolean {
                    if (p != null) onPilih(p.latitude, p.longitude)
                    return true
                }

                override fun longPressHelper(p: GeoPoint?): Boolean = false
            }
            peta.overlays.add(MapEventsOverlay(penerima))
            if (latitude != null && longitude != null) {
                val marker = Marker(peta)
                marker.position = GeoPoint(latitude, longitude)
                marker.title = "Lokasi terpilih"
                peta.overlays.add(marker)
            }
            peta.invalidate()
        }
    )
}
