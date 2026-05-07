package mx.itson.cheemstour

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.Marker
import com.google.android.gms.maps.model.MarkerOptions
import mx.itson.cheemstour.entities.Trip
import mx.itson.cheemstour.utils.RetrofitUtil
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class TripFromActivity : AppCompatActivity(), View.OnClickListener, OnMapReadyCallback {

    var map : GoogleMap? = null
    lateinit var name : EditText
    lateinit var city : EditText
    lateinit var btnSave : Button
    var latitude : Double = 0.0
    var longitude : Double = 0.0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_trip_from)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        name = findViewById(R.id.txt_name)
        city = findViewById(R.id.txt_city)
        btnSave = findViewById(R.id.btn_save)
        btnSave.setOnClickListener(this)

        val mapFragment = supportFragmentManager.findFragmentById(R.id.map_form) as SupportMapFragment
        mapFragment.getMapAsync(this)

    }

    override fun onMapReady( googleMap: GoogleMap) {

        try {
            map = googleMap
            map!!.mapType = GoogleMap.MAP_TYPE_HYBRID

            map?.clear()
            val latLng = LatLng(0.0, 0.0)

            map?.addMarker(MarkerOptions().position(latLng).draggable(true))
            map?.moveCamera(CameraUpdateFactory.newLatLng(latLng))
            map?.animateCamera(CameraUpdateFactory.zoomTo(8f))

            map?.setOnMarkerDragListener(object : GoogleMap.OnMarkerDragListener{
                override fun onMarkerDrag(p0: Marker) {

                }

                override fun onMarkerDragEnd(marker: Marker) {
                    val currentLatLng = marker.position
                    latitude = currentLatLng.latitude
                    longitude = currentLatLng.longitude

                    Log.d("Latitude",latitude.toString())
                    Log.d("Longitude",longitude.toString())

                }

                override fun onMarkerDragStart(p0: Marker) {

                }

            })

        } catch (ex : Exception) {
            Log.e("error loading map", ex.message.toString())
        }
    }

    override fun onClick(v: View?) {
        when(v?.id) {
            R.id.btn_save -> {
                save()
            }
        }
    }

    fun save() {
        val trip = Trip(
            null,
            name.text.toString(),
            city.text.toString(),
            latitude,
            longitude
        )

        val call: Call<Trip> = RetrofitUtil.getApi().saveTrip(trip)
        call.enqueue(object : Callback<Trip> {
            override fun onResponse(call: Call<Trip>, response: Response<Trip>) {
                if(response.isSuccessful) {
                    Toast.makeText(this@TripFromActivity, "Viaje guardado", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }

            override fun onFailure(call: Call<Trip>, t: Throwable) {
                Log.e("Error calling API", t.message.toString())
            }
        })
    }
}
