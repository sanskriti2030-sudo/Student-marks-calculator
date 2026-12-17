package com.example.basicpractice

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.basicpractice.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var names = ArrayList<String>()
    private var totals = ArrayList<Int>()
    private var results = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.addButton.setOnClickListener {

        if (binding.nameEd.text.isEmpty()||binding.mark1Ed.text.isEmpty()||binding.mark2Ed.text.isEmpty()||binding.mark3Ed.text.isEmpty()){

            Toast.makeText(this, "Fill all the text...", Toast.LENGTH_SHORT).show()

        } else{


                val name = binding.nameEd.text.toString()

                val marks1 = binding.mark1Ed.text.toString().toIntOrNull() ?: 0
                val marks2 = binding.mark2Ed.text.toString().toIntOrNull() ?: 0
                val marks3 = binding.mark3Ed.text.toString().toIntOrNull() ?: 0

                val total = marks1 + marks2 + marks3

                names.add(name)
                totals.add(total)

                binding.nameEd.text.clear()
                binding.mark1Ed.text.clear()
                binding.mark2Ed.text.clear()
                binding.mark3Ed.text.clear()

                results.clear()

                for (i in names.indices) {
                    val currentTotal = totals[i]
                    val percentage: Double = currentTotal / 3.0
                    val percentageText: String = String.format("%.2f", percentage)

                    val result = if (percentage >= 33) "Pass" else "Fail"

                    val line =
                        names[i] + " - Total: " + currentTotal + ", Percentage: " + percentageText + "%, Result: " + result
                    results.add(line)
                }

                binding.listView.visibility = View.VISIBLE

                val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, results)
                binding.listView.adapter = adapter

            }
        }
    }
}