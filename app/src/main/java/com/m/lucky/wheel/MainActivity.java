package com.m.lucky.wheel;

import android.animation.*;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.media.MediaPlayer;
import android.media.SoundPool;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.os.Bundle;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.webkit.*;
import android.widget.*;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.io.*;
import java.io.InputStream;
import java.text.*;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;

public class MainActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	
	private double n = 0;
	private double win = 0;
	private double light1 = 0;
	private double hh = 0;
	private double mm = 0;
	private double ss = 0;
	private double aa = 0;
	private double oo = 0;
	private double sound_1 = 0;
	private double sound_2 = 0;
	private double sound_3 = 0;
	private double sound_4 = 0;
	
	private ArrayList<Double> num = new ArrayList<>();
	
	private RelativeLayout relative;
	private LinearLayout f_1;
	private LinearLayout f_2;
	private LinearLayout f_3;
	private LinearLayout linear21;
	private LinearLayout linear5;
	private LinearLayout linear7;
	private LinearLayout linear22;
	private LinearLayout linear9;
	private TextView textview1;
	private LinearLayout linear23;
	private ImageView imageview8;
	private TextView textview6;
	private LinearLayout linear11;
	private LinearLayout linear4;
	private ImageView imageview4;
	private TextView total_spin;
	private ImageView imageview5;
	private TextView total_coin;
	private LinearLayout linear33;
	private LinearLayout linear24;
	private ScrollView vscroll1;
	private LinearLayout linear32;
	private RelativeLayout linear2;
	private LinearLayout linear8;
	private ImageView imageview1;
	private ImageView imageview3;
	private TextView textview4;
	private LinearLayout linear30;
	private LinearLayout linear27;
	private LinearLayout linear28;
	private ImageView imageview12;
	private LinearLayout linear31;
	private TextView textview7;
	private ImageView imageview11;
	private LinearLayout linear29;
	private TextView textview8;
	private ImageView light_2;
	private ImageView light_1;
	private ImageView light_3;
	
	private ObjectAnimator obj = new ObjectAnimator();
	private SharedPreferences bank;
	private ObjectAnimator animation = new ObjectAnimator();
	private TimerTask timer;
	private ObjectAnimator anim_2 = new ObjectAnimator();
	private Intent i = new Intent();
	private ObjectAnimator b_1 = new ObjectAnimator();
	private ObjectAnimator b_2 = new ObjectAnimator();
	private ObjectAnimator l_1 = new ObjectAnimator();
	private ObjectAnimator l_2 = new ObjectAnimator();
	private TimerTask t2;
	private Calendar c = Calendar.getInstance();
	private TimerTask t3;
	private Calendar c_box1 = Calendar.getInstance();
	private TimerTask t4;
	private Calendar c_box2 = Calendar.getInstance();
	private SoundPool s;
	private MediaPlayer m;
	private ObjectAnimator o = new ObjectAnimator();
	private ObjectAnimator a = new ObjectAnimator();
	private TimerTask dialogTimer;
	private TimerTask t5;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.main);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		relative = findViewById(R.id.relative);
		f_1 = findViewById(R.id.f_1);
		f_2 = findViewById(R.id.f_2);
		f_3 = findViewById(R.id.f_3);
		linear21 = findViewById(R.id.linear21);
		linear5 = findViewById(R.id.linear5);
		linear7 = findViewById(R.id.linear7);
		linear22 = findViewById(R.id.linear22);
		linear9 = findViewById(R.id.linear9);
		textview1 = findViewById(R.id.textview1);
		linear23 = findViewById(R.id.linear23);
		imageview8 = findViewById(R.id.imageview8);
		textview6 = findViewById(R.id.textview6);
		linear11 = findViewById(R.id.linear11);
		linear4 = findViewById(R.id.linear4);
		imageview4 = findViewById(R.id.imageview4);
		total_spin = findViewById(R.id.total_spin);
		imageview5 = findViewById(R.id.imageview5);
		total_coin = findViewById(R.id.total_coin);
		linear33 = findViewById(R.id.linear33);
		linear24 = findViewById(R.id.linear24);
		vscroll1 = findViewById(R.id.vscroll1);
		linear32 = findViewById(R.id.linear32);
		linear2 = findViewById(R.id.linear2);
		linear8 = findViewById(R.id.linear8);
		imageview1 = findViewById(R.id.imageview1);
		imageview3 = findViewById(R.id.imageview3);
		textview4 = findViewById(R.id.textview4);
		linear30 = findViewById(R.id.linear30);
		linear27 = findViewById(R.id.linear27);
		linear28 = findViewById(R.id.linear28);
		imageview12 = findViewById(R.id.imageview12);
		linear31 = findViewById(R.id.linear31);
		textview7 = findViewById(R.id.textview7);
		imageview11 = findViewById(R.id.imageview11);
		linear29 = findViewById(R.id.linear29);
		textview8 = findViewById(R.id.textview8);
		light_2 = findViewById(R.id.light_2);
		light_1 = findViewById(R.id.light_1);
		light_3 = findViewById(R.id.light_3);
		bank = getSharedPreferences("bank", Activity.MODE_PRIVATE);
		
		linear8.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				timer.cancel();
				t2.cancel();
				b_1.cancel();
				b_2.cancel();
				_click_animation();
				if (Double.parseDouble(total_spin.getText().toString()) > 0) {
					linear8.setEnabled(false);
					n = SKUtil.getRandom((int)(0), (int)(7));
					if (!bank.getString("spin", "").equals("")) {
						bank.edit().putString("spin", String.valueOf((long)(Double.parseDouble(bank.getString("spin", "")) - 1))).commit();
						total_spin.setText(bank.getString("spin", ""));
					}
					obj.setTarget(imageview1);
					obj.setPropertyName("rotation");
					obj.setFloatValues((float)(0), (float)(num.get((int)(n)).doubleValue()));
					obj.setDuration((int)(5500));
					obj.setInterpolator(new DecelerateInterpolator());
					obj.start();
				} else {
					SKUtil.showMessage(getApplicationContext(), "Not enough spin");
				}
			}
		});
		
		linear30.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				sound_4 = s.play((int)(4), 1.0f, 1.0f, 1, (int)(0), 1.0f);;
				if (textview7.getText().toString().equals("collect")) {
					if (o.isRunning()) {
						t4.cancel();
						t5.cancel();
						o.cancel();
						a.cancel();
					}
					bank.edit().putString("time", String.valueOf((long)(c.getTimeInMillis() + 7200000))).commit();
					c_box1.setTimeInMillis((long)(Double.parseDouble(bank.getString("time", ""))));
					textview7.setText(new SimpleDateFormat("hh:mm a").format(c_box1.getTime()));
					if (bank.getString("spin", "").equals("")) {
						bank.edit().putString("spin", "5").commit();
						_spinDialog("Congratulations!\nYou got 5 spin from spin box", "spin", 5, textview7);
					} else {
						bank.edit().putString("spin", String.valueOf((long)(Double.parseDouble(bank.getString("spin", "")) + 5))).commit();
						_spinDialog("Congratulations!\nYou got 5 spin from spin box", "spin", Double.parseDouble(bank.getString("spin", "")), textview7);
					}
				} else {
					SKUtil.showMessage(getApplicationContext(), "You will be able to collect reward at ".concat(textview7.getText().toString().concat(".")));
				}
			}
		});
		
		linear28.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				sound_4 = s.play((int)(4), 1.0f, 1.0f, 1, (int)(0), 1.0f);;
				if (textview8.getText().toString().equals("collect")) {
					c_box1 = Calendar.getInstance();
					_collect_coin();
					if (bank.contains("total")) {
						bank.edit().putString("total", String.valueOf((long)(Double.parseDouble(bank.getString("total", "")) + 20))).commit();
						bank.edit().putString("date", new SimpleDateFormat("ddMMyyyy").format(c_box1.getTime())).commit();
						_winDialog("Congratulations!\nYou got 20 coins from daily reward.", "img__2", Double.parseDouble(bank.getString("total", "")), total_coin);
					} else {
						bank.edit().putString("total", "20").commit();
						bank.edit().putString("date", new SimpleDateFormat("ddMMyyyy").format(c_box1.getTime())).commit();
						_winDialog("Congratulations!\nYou got 20 coins from daily reward.", "img__2", 20, total_coin);
					}
					if (l_1.isRunning()) {
						t2.cancel();
						t3.cancel();
						l_1.cancel();
						l_2.cancel();
					}
				} else {
					SKUtil.showMessage(getApplicationContext(), "sorry! can't collect reward");
				}
			}
		});
		
		obj.addListener(new Animator.AnimatorListener() {
			@Override
			public void onAnimationStart(Animator _param1) {
				sound_3 = s.play((int)(3), 1.0f, 1.0f, 1, (int)(0), 1.0f);;
			}
			
			@Override
			public void onAnimationEnd(Animator _param1) {
				if ((n + 1) == 1) {
					win = 100;
				}
				if ((n + 1) == 3) {
					win = 1000;
				}
				if ((n + 1) == 4) {
					win = 50;
				}
				if ((n + 1) == 5) {
					win = 5;
				}
				if ((n + 1) == 6) {
					win = 500;
				}
				if ((n + 1) == 7) {
					win = 20;
				}
				if ((n + 1) == 8) {
					win = 10;
				}
				if ((n + 1) == 2) {
					win = 0;
					if (bank.getString("total", "").equals("")) {
						_winDialog("Oops!\nYou earned ".concat("0".concat(" coins from wheel.")), "img__2", 00, total_coin);
					} else {
						_winDialog("Oops!\nYou earned ".concat("0".concat(" coins from wheel.")), "img__2", Double.parseDouble(bank.getString("total", "")), total_coin);
					}
				} else {
					if (bank.getString("total", "").equals("")) {
						bank.edit().putString("total", String.valueOf((long)(win))).commit();
						_winDialog("Congratulations!\nYou earned ".concat(String.valueOf((long)(win)).concat(" coins from wheel.")), "img__2", Double.parseDouble(bank.getString("total", "")), total_coin);
					} else {
						bank.edit().putString("total", String.valueOf((long)(Double.parseDouble(bank.getString("total", "")) + win))).commit();
						_winDialog("Congratulations!\nYou earned ".concat(String.valueOf((long)(win)).concat(" coins from wheel.")), "img__2", Double.parseDouble(bank.getString("total", "")), total_coin);
					}
				}
				linear8.setEnabled(true);
			}
			
			@Override
			public void onAnimationCancel(Animator _param1) {
				
			}
			
			@Override
			public void onAnimationRepeat(Animator _param1) {
				
			}
		});
	}
	
	private void initializeLogic() {
		/* Warning ⚠️⚠️⚠️

author: Nk_Nilandu
You can Follow my instragram:
https://www.instagram.com/nk_nilandu/?utm_source=qr
------------------
and also contact me with Facebook:
https://www.facebook.com/nk.nilandu
------------------
and contact me with gmail:
nknilandu00@gmail.com

Thank you


*/
		_transparent();
		c = Calendar.getInstance();
		num.add(Double.valueOf(3600));
		num.add(Double.valueOf(3645));
		num.add(Double.valueOf(3690));
		num.add(Double.valueOf(3735));
		num.add(Double.valueOf(3780));
		num.add(Double.valueOf(3825));
		num.add(Double.valueOf(3870));
		num.add(Double.valueOf(3915));
		
		vscroll1.setVerticalScrollBarEnabled(false);
		_resizeView(linear2, SKUtil.getDisplayWidthPixels(getApplicationContext()) / 1.4d, SKUtil.getDisplayWidthPixels(getApplicationContext()) / 1.4d);
		if (!bank.getString("spin", "").equals("")) {
			total_spin.setText(bank.getString("spin", ""));
		}
		if (!bank.getString("total", "").equals("")) {
			total_coin.setText(bank.getString("total", ""));
		}
		linear4.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)500, (int)5, 0xFFFF9800, 0xFFF1DEBD));
		linear11.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)500, (int)5, 0xFFFF9800, 0xFFF1DEBD));
		linear31.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)500, (int)2, 0xFFFF9800, 0xFFF1DEBD));
		linear29.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)500, (int)2, 0xFFFF9800, 0xFFF1DEBD));
		linear8.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)500, (int)15, 0xFFFF9800, 0xFFFFD54F));
		if (bank.getString("time", "").equals("")) {
			textview7.setText("collect");
			_box1_animation();
		} else {
			if (Double.parseDouble(bank.getString("time", "")) < c.getTimeInMillis()) {
				textview7.setText("collect");
				_box1_animation();
			} else {
				c_box1.setTimeInMillis((long)(Double.parseDouble(bank.getString("time", ""))));
				textview7.setText(new SimpleDateFormat("hh:mm a").format(c_box1.getTime()));
			}
		}
		if (bank.getString("date", "").equals(new SimpleDateFormat("ddMMyyyy").format(c.getTime()))) {
			_collect_coin();
		} else {
			textview8.setText("collect");
			_box2_animation();
		}
		_light_animation();
		_button_animation();
		s = new SoundPool((int)(4), AudioManager.STREAM_MUSIC, 0);
		sound_1 = s.load(getApplicationContext(), R.raw.win, 1);;
		sound_2 = s.load(getApplicationContext(), R.raw.coin_add, 1);;
		sound_3 = s.load(getApplicationContext(), R.raw.spin, 1);;
		sound_4 = s.load(getApplicationContext(), R.raw.click, 1);;
		m = MediaPlayer.create(getApplicationContext(), R.raw.music);
	}
	
	@Override
	public void onPause() {
		super.onPause();
		m.pause();
	}
	
	@Override
	public void onResume() {
		super.onResume();
		m.setLooping(true);
		m.start();
	}
	public void _click_animation() {
		sound_4 = s.play((int)(4), 1.0f, 1.0f, 1, (int)(0), 1.0f);;
		animation.setTarget(linear8);
		animation.setFloatValues((float)(0.8d), (float)(1));
		animation.setPropertyName("scaleX");
		animation.setDuration((int)(300));
		animation.start();
		anim_2.setTarget(linear8);
		anim_2.setFloatValues((float)(0.8d), (float)(1));
		anim_2.setPropertyName("scaleY");
		anim_2.setDuration((int)(300));
		anim_2.start();
	}
	
	
	public void _button_animation() {
		timer = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						b_1.setTarget(linear8);
						b_1.setPropertyName("scaleX");
						b_1.setFloatValues((float)(1), (float)(0.8d));
						b_1.setDuration((int)(1000));
						b_1.start();
						b_2.setTarget(linear8);
						b_2.setPropertyName("scaleY");
						b_2.setFloatValues((float)(1), (float)(0.8d));
						b_2.setDuration((int)(1000));
						b_2.start();
						t2 = new TimerTask() {
							@Override
							public void run() {
								runOnUiThread(new Runnable() {
									@Override
									public void run() {
										b_1.setTarget(linear8);
										b_1.setPropertyName("scaleX");
										b_1.setFloatValues((float)(0.8d), (float)(1));
										b_1.setDuration((int)(1000));
										b_1.start();
										b_2.setTarget(linear8);
										b_2.setPropertyName("scaleY");
										b_2.setFloatValues((float)(0.8d), (float)(1));
										b_2.setDuration((int)(1000));
										b_2.start();
									}
								});
							}
						};
						_timer.schedule(t2, (int)(1000));
					}
				});
			}
		};
		_timer.scheduleAtFixedRate(timer, (int)(0), (int)(2000));
	}
	
	
	public void _light_animation() {
		t2 = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						light1++;
						light_1.setRotation((float)(light1));
						light_2.setRotation((float)(light1));
						light_3.setRotation((float)(light1));
					}
				});
			}
		};
		_timer.scheduleAtFixedRate(t2, (int)(0), (int)(50));
	}
	
	
	public void _box1_animation() {
		t4 = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						o.setTarget(linear30);
						o.setPropertyName("rotation");
						o.setFloatValues((float)(1), (float)(20));
						o.setDuration((int)(350));
						o.setInterpolator(new BounceInterpolator());
						o.start();
						t5 = new TimerTask() {
							@Override
							public void run() {
								runOnUiThread(new Runnable() {
									@Override
									public void run() {
										a.setTarget(linear30);
										a.setPropertyName("rotation");
										a.setFloatValues((float)(20), (float)(1));
										a.setDuration((int)(350));
										a.setInterpolator(new BounceInterpolator());
										a.start();
									}
								});
							}
						};
						_timer.schedule(t5, (int)(350));
					}
				});
			}
		};
		_timer.scheduleAtFixedRate(t4, (int)(0), (int)(3000));
	}
	
	
	public void _collect_coin() {
		t4 = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						c_box2 = Calendar.getInstance();
						if (new SimpleDateFormat("a").format(c_box2.getTime()).equals("AM")) {
							hh = Double.parseDouble(new SimpleDateFormat("hh").format(c_box2.getTime())) - 23;
						}
						if (new SimpleDateFormat("a").format(c_box2.getTime()).equals("PM")) {
							if (new SimpleDateFormat("hh").format(c_box2.getTime()).equals("12")) {
								hh = Double.parseDouble(new SimpleDateFormat("hh").format(c_box2.getTime())) - 23;
							} else {
								hh = Double.parseDouble(new SimpleDateFormat("hh").format(c_box2.getTime())) - 11;
							}
						}
						mm = Double.parseDouble(new SimpleDateFormat("mm").format(c_box2.getTime())) - 59;
						ss = Double.parseDouble(new SimpleDateFormat("ss").format(c_box2.getTime())) - 59;
						textview8.setText(new DecimalFormat("00").format(hh).replace("-", "").concat(":".concat(new DecimalFormat("00").format(mm).replace("-", "").concat(":".concat(new DecimalFormat("00").format(ss).replace("-", ""))))));
						if (textview8.getText().toString().equals("00:00:00")) {
							t4.cancel();
							textview8.setText("collect");
							_box2_animation();
						}
					}
				});
			}
		};
		_timer.scheduleAtFixedRate(t4, (int)(0), (int)(1000));
	}
	
	
	public void _box2_animation() {
		t2 = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						l_1.setTarget(linear28);
						l_1.setPropertyName("rotation");
						l_1.setFloatValues((float)(1), (float)(-20));
						l_1.setDuration((int)(350));
						l_1.setInterpolator(new BounceInterpolator());
						l_1.start();
						t3 = new TimerTask() {
							@Override
							public void run() {
								runOnUiThread(new Runnable() {
									@Override
									public void run() {
										l_2.setTarget(linear28);
										l_2.setPropertyName("rotation");
										l_2.setFloatValues((float)(-20), (float)(1));
										l_2.setDuration((int)(350));
										l_2.setInterpolator(new BounceInterpolator());
										l_2.start();
									}
								});
							}
						};
						_timer.schedule(t3, (int)(350));
					}
				});
			}
		};
		_timer.scheduleAtFixedRate(t2, (int)(0), (int)(3000));
	}
	
	
	public void _ValueAnimation(final double _count, final double _duration, final TextView _textview) {
		android.animation.ValueAnimator animator = new android.animation.ValueAnimator();
		// here you set the range, from 0 to "count" value
		animator.setObjectValues(0, (int) _count);
		animator.addUpdateListener(new android.animation.ValueAnimator.AnimatorUpdateListener() {
			public void onAnimationUpdate(android.animation.ValueAnimator animation) {
				_textview.setText(String.valueOf(animation.getAnimatedValue()));
			}
		});
		// here you set the duration of the anim in ms
		animator.setDuration((int)_duration);
		animator.start();
		
	}
	
	
	public void _winDialog(final String _title, final String _name, final double _coin, final TextView _view) {
		sound_1 = s.play((int)(1), 1.0f, 1.0f, 1, (int)(0), 1.0f);;
		final AlertDialog nk = new AlertDialog.Builder(MainActivity.this).create();
		View inflate2 = getLayoutInflater ().inflate(R.layout.win_dialog, null);
		nk.setView(inflate2);
		nk.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
		final
		RelativeLayout linear1 = (RelativeLayout)inflate2.findViewById(R.id.linear1);
		final
		LinearLayout bgc = (LinearLayout)inflate2.findViewById(R.id.bgc);
		final
		LinearLayout button = (LinearLayout)inflate2.findViewById(R.id.button);
		final
		ImageView imageview1 = (ImageView)inflate2.findViewById(R.id.imageview1);
		final
		ImageView imageview2 = (ImageView)inflate2.findViewById(R.id.imageview2);
		final
		ImageView imageview3 = (ImageView)inflate2.findViewById(R.id.imageview3);
		final
		TextView textview1 = (TextView)inflate2.findViewById(R.id.textview1);
		dialogTimer = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						aa++;
						oo--;
						imageview2.setRotation((float)(aa));
						imageview3.setRotation((float)(oo));
					}
				});
			}
		};
		_timer.scheduleAtFixedRate(dialogTimer, (int)(0), (int)(20));
		textview1.setText(_title);
		imageview1.setImageResource(getResources().getIdentifier(_name, "drawable", getPackageName()));
		linear1.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)80, (int)10, 0xFFFF9800, 0xFFFF5722));
		button.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)500, (int)10, 0xFFFF9800, 0xFFF1DEBD));
		nk.setCancelable(false);
		button.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				dialogTimer.cancel();
				sound_2 = s.play((int)(2), 1.0f, 1.0f, 1, (int)(0), 1.0f);;
				nk.hide();
				android.animation.ValueAnimator animator = new android.animation.ValueAnimator();
				// here you set the range, from 0 to "count" value
				animator.setObjectValues(0, (int) _coin);
				animator.addUpdateListener(new android.animation.ValueAnimator.AnimatorUpdateListener() {
					public void onAnimationUpdate(android.animation.ValueAnimator animation) {
						total_coin.setText(String.valueOf(animation.getAnimatedValue()));
					}
				});
				// here you set the duration of the anim in ms
				animator.setDuration((int)1500);
				animator.start();
				
			}
		});
		nk.show();
	}
	
	
	public void _spinDialog(final String _title, final String _name, final double _coin, final TextView _view) {
		aa = 0;
		oo = 0;
		sound_1 = s.play((int)(1), 1.0f, 1.0f, 1, (int)(0), 1.0f);;
		final AlertDialog nk = new AlertDialog.Builder(MainActivity.this).create();
		View inflate2 = getLayoutInflater ().inflate(R.layout.win_dialog, null);
		nk.setView(inflate2);
		nk.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
		final
		RelativeLayout linear1 = (RelativeLayout)inflate2.findViewById(R.id.linear1);
		final
		LinearLayout bgc = (LinearLayout)inflate2.findViewById(R.id.bgc);
		final
		LinearLayout button = (LinearLayout)inflate2.findViewById(R.id.button);
		final
		ImageView imageview1 = (ImageView)inflate2.findViewById(R.id.imageview1);
		final
		ImageView imageview2 = (ImageView)inflate2.findViewById(R.id.imageview2);
		final
		ImageView imageview3 = (ImageView)inflate2.findViewById(R.id.imageview3);
		final
		TextView textview1 = (TextView)inflate2.findViewById(R.id.textview1);
		dialogTimer = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						aa++;
						oo--;
						imageview2.setRotation((float)(aa));
						imageview3.setRotation((float)(oo));
					}
				});
			}
		};
		_timer.scheduleAtFixedRate(dialogTimer, (int)(0), (int)(20));
		textview1.setText(_title);
		imageview1.setImageResource(getResources().getIdentifier(_name, "drawable", getPackageName()));
		linear1.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)80, (int)10, 0xFFFF9800, 0xFFFF5722));
		button.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)500, (int)10, 0xFFFF9800, 0xFFF1DEBD));
		nk.setCancelable(false);
		button.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				dialogTimer.cancel();
				sound_2 = s.play((int)(2), 1.0f, 1.0f, 1, (int)(0), 1.0f);;
				nk.hide();
				android.animation.ValueAnimator animator = new android.animation.ValueAnimator();
				// here you set the range, from 0 to "count" value
				animator.setObjectValues(0, (int) _coin);
				animator.addUpdateListener(new android.animation.ValueAnimator.AnimatorUpdateListener() {
					public void onAnimationUpdate(android.animation.ValueAnimator animation) {
						total_spin.setText(String.valueOf(animation.getAnimatedValue()));
					}
				});
				// here you set the duration of the anim in ms
				animator.setDuration((int)1500);
				animator.start();
				
			}
		});
		nk.show();
	}
	
	
	public void _transparent() {
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) { 
			Window w = this.getWindow();w.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
			w.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
			w.setStatusBarColor(0xFF008375); w.setFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS, WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS); }
	}
	
	
	public void _resizeView(final View _v, final double _w, final double _h) {
		LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int)_w, (int)_h);
		_v.setLayoutParams(layoutParams);
	}
	
}