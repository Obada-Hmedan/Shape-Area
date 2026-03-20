package com.info.shapearea82

import android.app.AlertDialog
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.support.v4.app.Fragment
import android.support.v4.app.NotificationCompat
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import kotlinx.android.synthetic.main.fragment_rectangle.view.*

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [RectangleFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class RectangleFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragmentval
        val view=inflater.inflate(R.layout.fragment_rectangle, container, false)
        view.button2.setOnClickListener {
            val L=view.editTextTextPersonName2.text.toString().toDouble()
            val H=view.editTextTextPersonName3.text.toString().toDouble()

            val A=L*H

            val builder=AlertDialog.Builder(context)
            builder.setTitle("")
            builder.setMessage("$A")
            builder.setPositiveButton("موافيق"){_:DialogInterface,_:Int ->


            }
            builder.setNeutralButton("المحيط"){_:DialogInterface,_:Int ->
                val A=(2*L)+(2*H)
                Toast.makeText(context,"$A",Toast.LENGTH_SHORT).show()

            }

            val dialog=builder.create()
            dialog.show()

        }
        return view
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment RectangleFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            RectangleFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}