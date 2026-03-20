package com.info.shapearea82

import android.app.AlertDialog
import android.os.Bundle
import android.support.v4.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import kotlinx.android.synthetic.main.customdialog.*
import kotlinx.android.synthetic.main.customdialog.view.*
import kotlinx.android.synthetic.main.customdialog.view.editTextTextPersonName6
import kotlinx.android.synthetic.main.fragment_triangle.*
import kotlinx.android.synthetic.main.fragment_triangle.view.*
import kotlinx.android.synthetic.main.fragment_triangle.view.editTextTextPersonName4

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [TriangleFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class TriangleFragment : Fragment() {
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
        // Inflate the layout for this fragment
        val view=inflater.inflate(R.layout.fragment_triangle, container, false)

        view.button6.setOnClickListener {
            val B = view.editTextTextPersonName4.text.toString().toDouble()
            val H = view.editTextTextPersonName5.text.toString().toDouble()
            val A = 0.5 * B * H

            view.textView.text = A.toString()
        }
            view.button7.setOnClickListener {

                val inflater=LayoutInflater.from(context)
                val ooooooooooo=inflater.inflate(R.layout.customdialog,null)

                val builder=AlertDialog.Builder(context)
                builder.setView(ooooooooooo)

                val dialog=builder.create()
                dialog.show()

                ooooooooooo.button9.setOnClickListener {
                    val S1=ooooooooooo.editTextTextPersonName6.text.toString().toDouble()
                    val S2=ooooooooooo.editTextTextPersonName7.text.toString().toDouble()
                    val S3=ooooooooooo.editTextTextPersonName8.text.toString().toDouble()

                    val Pt=S1+S2+S3

                    view.textView2.text=Pt.toString()

                }

               ooooooooooo.button8.setOnClickListener {
                   dialog.cancel()
               }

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
         * @return A new instance of fragment TriangleFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            TriangleFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}