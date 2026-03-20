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
import kotlinx.android.synthetic.main.fragment_square.*
import kotlinx.android.synthetic.main.fragment_square.view.*
import kotlinx.android.synthetic.main.fragment_square.view.editTextTextPersonName

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [SquareFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class SquareFragment : Fragment() {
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
        val view=inflater.inflate(R.layout.fragment_square, container, false)
        view.button.setOnClickListener {
            val S=view.editTextTextPersonName.text.toString().toDouble()
            val b=S*S

            val builder=AlertDialog.Builder(context)
            builder.setTitle("")
            builder.setMessage("$b")
            builder.setPositiveButton("موافيق"){_:DialogInterface,_:Int ->


            }
            builder.setNeutralButton("المحيط"){_:DialogInterface,_:Int ->
                val A=S*4

                val channel_id="channel_01"
                val id=1234

                val important=NotificationManager.IMPORTANCE_HIGH
                val mchannel=NotificationChannel(channel_id,"obada",important)
                val notification=NotificationCompat.Builder(requireContext(),channel_id)
                    .setSmallIcon(R.drawable.mu_icon_foreground)
                    .setContentTitle("")
                    .setContentText("$A")
                    .build()

                val intent=Intent(context,MainActivity::class.java)
                val pendingIntent=PendingIntent.getActivity(context,0,intent,PendingIntent.FLAG_UPDATE_CURRENT)
                notification.contentIntent=pendingIntent

                val notificationManager=requireContext().getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
                notificationManager.createNotificationChannel(mchannel)
                notificationManager.notify(id, notification)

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
         * @return A new instance of fragment SquareFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            SquareFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}