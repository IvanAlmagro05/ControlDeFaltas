package com.example.controldefaltas

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*

class AlumnoAdapter (private val context: Context, private val lista: List<Alumno>):
    android.widget.ArrayAdapter<Alumno>(context,0,lista){
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val alumno = lista[position]
        val view = convertView ?:
    LayoutInflater.from(context).inflate(android.R.layout.simple_list_item_multiple_choice,parent,false)
        val text = view.findViewById<TextView>(android.R.id.text1)
        text.text = "${alumno.nombre} - Faltas: ${alumno.faltas}"
        return view
    }
}