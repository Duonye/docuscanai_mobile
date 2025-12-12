// File: DocumentDetailFragment.kt
package com.example.docuscanai.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.docuscanai.R
import com.example.docuscanai.data.Document

class DocumentDetailFragment : Fragment() {

    companion object {
        private const val ARG_TEXT = "text"
        private const val ARG_TYPE = "type"

        fun newInstance(text: String, type: String): DocumentDetailFragment {
            val fragment = DocumentDetailFragment()
            val args = Bundle()
            args.putString(ARG_TEXT, text)
            args.putString(ARG_TYPE, type)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_document_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val textView = view.findViewById<TextView>(R.id.tvContent)
        val text = arguments?.getString(ARG_TEXT) ?: ""
        val type = arguments?.getString(ARG_TYPE) ?: ""

        textView.text = if (text.isNotEmpty()) text else "No $type text available"
    }
}