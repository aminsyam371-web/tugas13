package com.example.tugas13

import android.content.ContentValues
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AddActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etUsia = findViewById<EditText>(R.id.etUsia)
        val rgJenisKelamin = findViewById<RadioGroup>(R.id.rgJenisKelamin)
        val btnTambah = findViewById<Button>(R.id.btnTambah)

        val dbHelper = DBHelper(this)

        btnTambah.setOnClickListener {

            val nama = etNama.text.toString()
            val usia = etUsia.text.toString()

            val selectedId = rgJenisKelamin.checkedRadioButtonId
            val jenisKelamin =
                if (selectedId != -1)
                    findViewById<RadioButton>(selectedId).text.toString()
                else ""

            if (nama.isEmpty() || usia.isEmpty() || jenisKelamin.isEmpty()) {
                Toast.makeText(this, "Lengkapi semua data", Toast.LENGTH_SHORT).show()
            } else {
                val db = dbHelper.writableDatabase
                val values = ContentValues().apply {
                    put("nama", nama)
                    put("jenis_kelamin", jenisKelamin)
                    put("usia", usia.toIntOrNull() ?: 0)

                }
                db.insert("data_pribadi", null, values)
                db.close()

                Toast.makeText(this, "Data berhasil disimpan", Toast.LENGTH_SHORT).show()

                etNama.text.clear()
                etUsia.text.clear()
                rgJenisKelamin.clearCheck()
            }
        }
    }
}
