package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ui.HeaderSimple;

/* loaded from: classes9.dex */
public final class ScreenPasscodeBinding implements ViewBinding {
    public final ImageView accessMFLogo;
    public final TextView btn0;
    public final TextView btn1;
    public final TextView btn2;
    public final TextView btn3;
    public final TextView btn4;
    public final TextView btn5;
    public final TextView btn6;
    public final TextView btn7;
    public final TextView btn8;
    public final TextView btn9;
    public final TextView btnDelete;
    public final ImageView btnFingerprint;
    public final TextView error;
    public final HeaderSimple fingerprintHeader;
    public final ImageView fingerprintIcon;
    public final LinkSimple fingerprintRetry;
    public final LinkSimple fingerprintUsePin;
    public final LinearLayout fingerprintWrapper;
    public final HeaderSimple header;
    public final LinkSimple logout;
    public final ImageView pin1;
    public final View pin1Underscore;
    public final ImageView pin2;
    public final View pin2Underscore;
    public final ImageView pin3;
    public final View pin3Underscore;
    public final ImageView pin4;
    public final View pin4Underscore;
    public final LinearLayout pinWrapper;
    public final LinearLayout pins;
    public final LinearLayout pinsUnderscores;
    private final LinearLayout rootView;

    private ScreenPasscodeBinding(LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, ImageView imageView2, TextView textView12, HeaderSimple headerSimple, ImageView imageView3, LinkSimple linkSimple, LinkSimple linkSimple2, LinearLayout linearLayout2, HeaderSimple headerSimple2, LinkSimple linkSimple3, ImageView imageView4, View view, ImageView imageView5, View view2, ImageView imageView6, View view3, ImageView imageView7, View view4, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5) {
        this.rootView = linearLayout;
        this.accessMFLogo = imageView;
        this.btn0 = textView;
        this.btn1 = textView2;
        this.btn2 = textView3;
        this.btn3 = textView4;
        this.btn4 = textView5;
        this.btn5 = textView6;
        this.btn6 = textView7;
        this.btn7 = textView8;
        this.btn8 = textView9;
        this.btn9 = textView10;
        this.btnDelete = textView11;
        this.btnFingerprint = imageView2;
        this.error = textView12;
        this.fingerprintHeader = headerSimple;
        this.fingerprintIcon = imageView3;
        this.fingerprintRetry = linkSimple;
        this.fingerprintUsePin = linkSimple2;
        this.fingerprintWrapper = linearLayout2;
        this.header = headerSimple2;
        this.logout = linkSimple3;
        this.pin1 = imageView4;
        this.pin1Underscore = view;
        this.pin2 = imageView5;
        this.pin2Underscore = view2;
        this.pin3 = imageView6;
        this.pin3Underscore = view3;
        this.pin4 = imageView7;
        this.pin4Underscore = view4;
        this.pinWrapper = linearLayout3;
        this.pins = linearLayout4;
        this.pinsUnderscores = linearLayout5;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPasscodeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPasscodeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_passcode, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPasscodeBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        int i = R.id.accessMFLogo;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.btn0;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.btn1;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.btn2;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.btn3;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView4 != null) {
                            i = R.id.btn4;
                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView5 != null) {
                                i = R.id.btn5;
                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView6 != null) {
                                    i = R.id.btn6;
                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView7 != null) {
                                        i = R.id.btn7;
                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView8 != null) {
                                            i = R.id.btn8;
                                            TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView9 != null) {
                                                i = R.id.btn9;
                                                TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView10 != null) {
                                                    i = R.id.btnDelete;
                                                    TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView11 != null) {
                                                        i = R.id.btnFingerprint;
                                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                        if (imageView2 != null) {
                                                            i = R.id.error;
                                                            TextView textView12 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView12 != null) {
                                                                i = R.id.fingerprintHeader;
                                                                HeaderSimple headerSimple = (HeaderSimple) ViewBindings.findChildViewById(view, i);
                                                                if (headerSimple != null) {
                                                                    i = R.id.fingerprintIcon;
                                                                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                    if (imageView3 != null) {
                                                                        i = R.id.fingerprintRetry;
                                                                        LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
                                                                        if (linkSimple != null) {
                                                                            i = R.id.fingerprintUsePin;
                                                                            LinkSimple linkSimple2 = (LinkSimple) ViewBindings.findChildViewById(view, i);
                                                                            if (linkSimple2 != null) {
                                                                                i = R.id.fingerprintWrapper;
                                                                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                if (linearLayout != null) {
                                                                                    i = R.id.header;
                                                                                    HeaderSimple headerSimple2 = (HeaderSimple) ViewBindings.findChildViewById(view, i);
                                                                                    if (headerSimple2 != null) {
                                                                                        i = R.id.logout;
                                                                                        LinkSimple linkSimple3 = (LinkSimple) ViewBindings.findChildViewById(view, i);
                                                                                        if (linkSimple3 != null) {
                                                                                            i = R.id.pin1;
                                                                                            ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                            if (imageView4 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.pin1Underscore))) != null) {
                                                                                                i = R.id.pin2;
                                                                                                ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                                if (imageView5 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.pin2Underscore))) != null) {
                                                                                                    i = R.id.pin3;
                                                                                                    ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                                    if (imageView6 != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.pin3Underscore))) != null) {
                                                                                                        i = R.id.pin4;
                                                                                                        ImageView imageView7 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                                        if (imageView7 != null && (findChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.pin4Underscore))) != null) {
                                                                                                            i = R.id.pinWrapper;
                                                                                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                            if (linearLayout2 != null) {
                                                                                                                i = R.id.pins;
                                                                                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                if (linearLayout3 != null) {
                                                                                                                    i = R.id.pinsUnderscores;
                                                                                                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (linearLayout4 != null) {
                                                                                                                        return new ScreenPasscodeBinding((LinearLayout) view, imageView, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, imageView2, textView12, headerSimple, imageView3, linkSimple, linkSimple2, linearLayout, headerSimple2, linkSimple3, imageView4, findChildViewById, imageView5, findChildViewById2, imageView6, findChildViewById3, imageView7, findChildViewById4, linearLayout2, linearLayout3, linearLayout4);
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
