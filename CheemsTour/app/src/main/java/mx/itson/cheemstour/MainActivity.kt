package mx.itson.cheemstour

import android.os.Bundle
import android.view.View
import android.util.Log
import android.content.Intent
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import mx.itson.cheemstour.entities.Trip
import mx.itson.cheemstour.utils.RetrofitUtil
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity(), View.OnClickListener {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnTripMap = findViewById<Button>(R.id.btnTripMap)
        btnTripMap.setOnClickListener(this)

        val btnAddTrip = findViewById<Button>(R.id.btnAddTrip)
        btnAddTrip.setOnClickListener(this)

    }

    override fun onClick(v: View) {
        when(v.id){
            R.id.btnTripMap -> {
                val intentMap = Intent(this, TripMapActivity::class.java)
                startActivity(intentMap)
            }
            R.id.btnAddTrip -> {
                val intentForm = Intent(this, TripFromActivity::class.java)
                startActivity(intentForm)
            }
        }
    }
}
