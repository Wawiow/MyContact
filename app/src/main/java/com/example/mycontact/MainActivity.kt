package com.example.mycontact

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mycontact.data.AppDatabase
import com.example.mycontact.data.Contact
import com.example.mycontact.data.ContactDao
import com.example.mycontact.databinding.ActivityMainBinding
import com.example.mycontact.databinding.FormContactBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private lateinit var contactViewAdapter: ContactViewAdapter

    //utk mengambildata dan mengelola data contact
    //kita butuh interface/model yg sudah dibuat

    private val contactDao by lazy { AppDatabase.get(this).contactDao() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)

        //assign contactview adapter
        contactViewAdapter = ContactViewAdapter(
            onEdit = {contact -> showEditDialog(contact)},
            onDelete = {contact -> showDeleteDialog(contact)}
        )

        setContentView(binding.root)

        with(binding){
            rvContact.apply {
                adapter = contactViewAdapter
                layoutManager = LinearLayoutManager(this@MainActivity)
            }
            btnAdd.setOnClickListener { showAddDialog() }

        }

    }

    override fun onResume() {
        super.onResume()
        refreshList()
    }

    private fun refreshList(){
        lifecycleScope.launch {
            //ambil data dari getAll tapi gunakan item thread
            var items = withContext(Dispatchers.IO){contactDao.getAll()}

            //update data ke adappter
            contactViewAdapter.setItems(items)
        }
    }

    private fun showAddDialog(){
        //binding UI form
        val binding = FormContactBinding.inflate(layoutInflater)

        //buat dialog
        var builder = AlertDialog.Builder(this@MainActivity)
        builder.setTitle("Add new Contact")
        //
        builder.setView(binding.root)

        //bikin positive button
        builder.setPositiveButton("Save"){dialog, which ->
            val name = binding.edtName.text.toString().trim()
            val phone = binding.edtPhone.text.toString().trim()

            if (name.isNotEmpty()&&phone.isNotEmpty()){
                //tambahkan ke database
                lifecycleScope.launch (Dispatchers.IO){
                    //pindah ke bg thread
                    contactDao.insert(Contact(name = name, phone = phone))
                    withContext(Dispatchers.Main){
                        refreshList()
                    }
                }
            }else{
                //tampilkan error
                Toast.makeText(
                    this@MainActivity,
                    "nama dan phone harus diisi",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        builder.setNeutralButton("Cancel"){dialog, _ ->
            dialog.dismiss()
        }

        val dialog = builder.create()
        dialog.show()
    }

    //fungsi utk menampilkan edit form
    private fun showEditDialog(contact: Contact){

    }

    //fungsi utk menampilkan delete dialog
    private fun showDeleteDialog(contact: Contact){

    }
}