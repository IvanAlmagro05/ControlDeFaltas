package com.example.controldefaltas

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.*



class MainActivity: AppCompatActivity(){
    val listaAlumnos = mutableListOf<Alumno>()
    lateinit var adapter: ArrayAdapter<Alumno>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtAlumno = findViewById<EditText>(R.id.edtAlumno)
        val btnAgregar = findViewById<Button>(R.id.bntAgregar)
        val listAlumnos = findViewById<ListView>(R.id.listAlumnos)
        val btnLimpiar = findViewById<Button>(R.id.btnLimpiar)

        adapter = AlumnoAdapter(this, listaAlumnos)
        listAlumnos.adapter = adapter
        listAlumnos.choiceMode = ListView.CHOICE_MODE_MULTIPLE

        btnAgregar.setOnClickListener {
            val nombre = edtAlumno.text.toString()
            if (nombre.isNotEmpty()) {
                val alumno = Alumno(nombre)
                listaAlumnos.add(alumno)
                adapter.notifyDataSetChanged()
                edtAlumno.text.clear()
            } else {
                Toast.makeText(this, "Introduce un nombre", Toast.LENGTH_SHORT).show()
            }
        }

        //Marcar faltas al pulsar un alumno
        listAlumnos.setOnItemClickListener{_,_,position,_->
            val alumno =listaAlumnos[position]
            alumno.faltas++
            adapter.notifyDataSetChanged()
        }

        btnLimpiar.setOnClickListener {
            edtAlumno.setText("")
            listaAlumnos.clear()
            adapter.notifyDataSetChanged()
            edtAlumno.clearFocus()
        }

    }
}
