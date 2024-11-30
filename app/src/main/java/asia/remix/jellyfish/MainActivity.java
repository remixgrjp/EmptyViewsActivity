package asia.remix.jellyfish;

import android.os.Bundle;
import android.util.Log;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity{
	final static String TAG= "MainActivity";

	@Override
	public void onStart(){//onCreate → onStart → onResume ／ onRestart → onStart → onResume
		super.onStart();
		Log.d( TAG, "onStart()" );
	}

	@Override
	public void onResume(){
		super.onResume();
		Log.d( TAG, "onResume()" );
	}

	@Override
	public void onPause(){//→ onResume()
		super.onPause();
		Log.d( TAG, "onPause()" );
	}

	@Override
	public void onStop(){//→ onRestart() → onStart()
		super.onStop();
		Log.d( TAG, "onStop()" );
	}

	@Override
	public void onDestroy(){//onPause() → onStop() → onDestroy()
		super.onDestroy();
		Log.d( TAG, "onDestroy()" );
	}

	@Override
	public void onWindowFocusChanged( boolean hasFocus ){
		Log.d( TAG, String.format( "onWindowFocusChanged( %s )", hasFocus ) );
	}

	@Override
	protected void onCreate( Bundle savedInstanceState ){
		super.onCreate( savedInstanceState );
		EdgeToEdge.enable( this );
		setContentView( R.layout.activity_main );
		ViewCompat.setOnApplyWindowInsetsListener( findViewById( R.id.main ), ( v, insets )->{
			Insets systemBars = insets.getInsets( WindowInsetsCompat.Type.systemBars() );
			v.setPadding( systemBars.left, systemBars.top, systemBars.right, systemBars.bottom );
			return insets;
		} );

		findViewById( R.id.fab ).setOnClickListener( view->showPopupMenu( view ) );
	}

	void showPopupMenu( View v ){
		//PopupMenu を作成
		PopupMenu popupMenu= new PopupMenu( this, v );

		//メニューリソースをインフレート
		MenuInflater inflater= popupMenu.getMenuInflater();
		inflater.inflate( R.menu.menu_main, popupMenu.getMenu() );

		//メニュー項目のクリックリスナー
		popupMenu.setOnMenuItemClickListener( menuItem->{
			switch( menuItem.getItemId() ){
			case R.id.item1://error: constant expression required >= Gradle Plugin 8.0.0 gradle.properties "android.nonFinalResIds=false"
				Log.d( TAG, "onClick() item 1" );
				return true;
			case R.id.item2://https://developer.android.com/build/optimize-your-build?hl=ja#use-non-constant-r-classes
				Log.d( TAG, "onClick() item 2" );
				return true;
			default:
				return false;
			}
		} );

		popupMenu.show();
	}
}