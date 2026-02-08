package com.example.tugas13

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // 👉 DEKLARASI VARIABEL DI SINI
    private lateinit var dbHelper: DBHelper
    private lateinit var listView: ListView
    private lateinit var dataList: ArrayList<String>
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = DBHelper(this)
        listView = findViewById(R.id.listData)

        dataList = ArrayList()
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, dataList)
        listView.adapter = adapter

        val btnTambah = findViewById<Button>(R.id.btnTambah)
        btnTambah.setOnClickListener {
            startActivity(Intent(this, AddActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        tampilData()
    }

    private fun tampilData() {
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM data_pribadi", null)

        dataList.clear()

        if (cursor.moveToFirst()) {
            do {
                val nama = cursor.getString(cursor.getColumnIndexOrThrow("nama"))
                val jk = cursor.getString(cursor.getColumnIndexOrThrow("jenis_kelamin"))
                val usia = cursor.getInt(cursor.getColumnIndexOrThrow("usia"))

                dataList.add("Nama: $nama\nJK: $jk\nUsia: $usia")

            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        adapter.notifyDataSetChanged()
    }
}
