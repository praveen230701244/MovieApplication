package com.example.movieapplication


import android.os.Bundle
import android.view.*
import android.widget.EditText
import androidx.fragment.app.Fragment

class MovieBasicFragment : Fragment() {

    lateinit var etMovieId: EditText
    lateinit var etName: EditText
    lateinit var etLanguage: EditText
    lateinit var etYear: EditText
    lateinit var etCategory: EditText
    lateinit var etDuration: EditText
    lateinit var etRating: EditText

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_movie_basic, container, false)

        etMovieId = view.findViewById(R.id.etMovieId)
        etName = view.findViewById(R.id.etName)
        etLanguage = view.findViewById(R.id.etLanguage)
        etYear = view.findViewById(R.id.etYear)
        etCategory = view.findViewById(R.id.etCategory)
        etDuration = view.findViewById(R.id.etDuration)
        etRating = view.findViewById(R.id.etRating)

        return view
    }
}