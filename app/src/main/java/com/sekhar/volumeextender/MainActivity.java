package com.sekhar.volumeextender;

import android.Manifest; import android.content.Intent; import android.content.pm.PackageManager; import android.os.Build; import android.os.Bundle; import android.widget.Button; import android.widget.SeekBar; import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity; import androidx.core.app.ActivityCompat; import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {
 private SeekBar boostBar; private TextView valueText; private Button toggleButton;
 @Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_main);boostBar=findViewById(R.id.boostBar);valueText=findViewById(R.id.valueText);toggleButton=findViewById(R.id.toggleButton);
  if(Build.VERSION.SDK_INT>=33&&ContextCompat.checkSelfPermission(this,Manifest.permission.POST_NOTIFICATIONS)!=PackageManager.PERMISSION_GRANTED)ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.POST_NOTIFICATIONS},10);
  boostBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){public void onProgressChanged(SeekBar s,int p,boolean u){valueText.setText(p+"% boost");Intent i=new Intent(MainActivity.this,VolumeService.class).setAction(VolumeService.ACTION_SET).putExtra(VolumeService.EXTRA_BOOST,p);ContextCompat.startForegroundService(MainActivity.this,i);}public void onStartTrackingTouch(SeekBar s){}public void onStopTrackingTouch(SeekBar s){}});
  toggleButton.setOnClickListener(v->{Intent i=new Intent(this,VolumeService.class).setAction(VolumeService.ACTION_TOGGLE).putExtra(VolumeService.EXTRA_BOOST,boostBar.getProgress());ContextCompat.startForegroundService(this,i);toggleButton.setText("BOOSTER RUNNING");});
 }
}
