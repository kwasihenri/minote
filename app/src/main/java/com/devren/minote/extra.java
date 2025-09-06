package com.devren.minote;

public class extra {
    /*
    passcodeBox=findViewById(R.id.passcode_box);
    passcodeEditText=findViewById(R.id.passcode_et);
    passcodeBtn=findViewById(R.id.passcode_btn);
    passcodeEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(6)});
    passcodeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String passcodeGiven=passcodeEditText.getText().toString();
                if(passcodeGiven.length()<4){
                    Toast.makeText(MainActivity.this, "passcode must be between 4 and 6", Toast.LENGTH_SHORT).show();
                }else{
                    if(passcodeGiven.equals(lock)){
                        MyAdapter.currentRunnable.run();
                    }else{
                        Toast.makeText(MainActivity.this, "incorrect passcode", Toast.LENGTH_SHORT).show();
                        passcodeEditText.setText("");
                        passcodeEditText.setHint("Enter code to proceed");
                        passcodeBox.setVisibility(View.GONE);
                        InputMethodManager imm=(InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                        imm.hideSoftInputFromWindow(passcodeEditText.getWindowToken(),0);
                    }
                }

            }
        });

        public static boolean isLockSet(Context context){
        lock=sharedPreferences.getString("lock", "unset");
        if(lock=="unset"){
            AlertDialog.Builder builder=new AlertDialog.Builder(context);
            builder.setTitle("Enter A Passcode to be used for your locked Notes");
            final EditText input=new EditText(context);
            input.setInputType(InputType.TYPE_CLASS_NUMBER);
            input.setFilters(new InputFilter[]{new InputFilter.LengthFilter(6)});
            builder.setView(input);
            builder.setPositiveButton("SET", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    String passcode=input.getText().toString();
                    if(passcode.length()<4){
                        Toast.makeText(context, "code must be between four or six numbers", Toast.LENGTH_SHORT).show();
                        isLockSet(context);
                    }else{
                        SharedPreferences.Editor editor=sharedPreferences.edit();
                        editor.putString("lock",passcode);
                        if(editor.commit()){
                            lock=passcode;
                        }
                        isLockSet(context);
                    }

                }
            });
            builder.setCancelable(false);
            builder.show();
        }
        return true;

    }


        <RelativeLayout
        android:id="@+id/passcode_box"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_centerInParent="true"
        android:layout_marginStart="20dp"
        android:layout_marginTop="20dp"
        android:layout_marginEnd="20dp"
        android:layout_marginBottom="20dp"
        android:background="@drawable/freegradient"
        android:padding="10dp"
        android:visibility="visible">

        <EditText
            android:id="@+id/passcode_et"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_centerVertical="true"
            android:layout_toLeftOf="@id/passcode_btn"
            android:inputType="number"
            android:visibility="visible" />

        <Button
            android:id="@+id/passcode_btn"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_centerVertical="true"
            android:layout_toStartOf="@id/passcode_closebtn"
            android:text="DONE" />

        <Button
            android:id="@+id/passcode_closebtn"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_alignParentEnd="true"
            android:layout_centerVertical="true"
            android:onClick="closeBox"
            android:text="close" />

    </RelativeLayout>




     */
}
