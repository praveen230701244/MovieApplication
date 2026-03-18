package com.example.movieapplication

import android.os.Bundle
import android.view.*
import android.widget.EditText
import androidx.fragment.app.Fragment

class MovieAdditionalFragment : Fragment() {

    lateinit var etCast: EditText
    lateinit var etDirector: EditText
    lateinit var etMusic: EditText
    lateinit var etProducer: EditText

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_movie_additional, container, false)

        etCast = view.findViewById(R.id.etCast)
        etDirector = view.findViewById(R.id.etDirector)
        etMusic = view.findViewById(R.id.etMusic)
        etProducer = view.findViewById(R.id.etProducer)

        return view
    }
}