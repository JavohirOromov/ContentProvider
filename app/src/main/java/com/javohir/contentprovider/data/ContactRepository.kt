package com.javohir.contentprovider.data

import android.content.ContentResolver
import android.content.Context
import android.provider.ContactsContract

/**
 * Created by: Javohir Oromov macos
 * Project: ContentProvider
 * Package: com.javohir.contentprovider.data
 * Description: Contact Repository
 */
class ContactRepository(private val context: Context) {

    fun loadContacts(): List<ContactItem>{
        val resolver: ContentResolver = context.contentResolver
        val uri = ContactsContract.CommonDataKinds.Phone.CONTENT_URI
        val projection: Array<String> = arrayOf(
            ContactsContract.CommonDataKinds.Phone._ID,
            ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME,
            ContactsContract.CommonDataKinds.Phone.NUMBER
        )
        val sortOrder: String = "${ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME} ASC"
        val result: MutableList<ContactItem> = mutableListOf()
        resolver.query(uri,projection,  null,null,sortOrder)?.use { cursor ->
            val idIndex: Int = cursor.getColumnIndexOrThrow(
                ContactsContract.CommonDataKinds.Phone._ID
            )
            val nameIndex: Int = cursor.getColumnIndexOrThrow(
                ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME
            )
            val numberIndex: Int = cursor.getColumnIndexOrThrow(
                ContactsContract.CommonDataKinds.Phone.NUMBER
            )

            while (cursor.moveToNext()){
                val id: Long = cursor.getLong(idIndex)
                val name: String = cursor.getString(nameIndex)?.trim().orEmpty()
                val number: String = cursor.getString(numberIndex)?.trim().orEmpty()
                if(name.isNotEmpty() && number.isNotEmpty()){
                    result.add(
                        ContactItem(
                            id = id,
                            name = name,
                            phoneNumber = number,
                        )
                    )
                }
            }
        }
        return result
    }

}