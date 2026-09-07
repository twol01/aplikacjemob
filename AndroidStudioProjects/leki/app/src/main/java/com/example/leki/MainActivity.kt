package com.example.leki

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CalendarView
import android.widget.EditText
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btn1 = findViewById<Button>(R.id.button);
        val listview = findViewById<ListView>(R.id.listview);
        val calendar = findViewById<CalendarView>(R.id.calendarView);
        val textview = findViewById<TextView>(R.id.textView);
        var taskList = ArrayList<Tasks>()

        val adapter = TaskAdapter(taskList)
        listview.adapter =adapter


        var choosenyear = 0;
        var choosenmonth = 0;
        var choosenday = 0;

        calendar.setOnDateChangeListener { view, year, month, day ->
            choosenyear = year;
            choosenmonth = month
            choosenday = day

        }

        btn1.setOnClickListener {
            val builder = AlertDialog.Builder(this);
            builder.setTitle("Wpisz")

            val input = EditText(this);
            builder.setView(input)

            builder.setPositiveButton("OK"){ dialog, which
                ->

                val nazwa = input.text.toString()
                val datafull = "$choosenyear.$choosenmonth.$choosenday"
                taskList.add(Tasks(nazwa,datafull))
                adapter.notifyDataSetChanged();

            }
            builder.setNegativeButton("anuluj"){dialog, wich -> dialog.cancel()}
            builder.show()
        }













    }





}