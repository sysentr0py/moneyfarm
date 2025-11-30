package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.camera.view.PreviewView;
import androidx.cardview.widget.CardView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.HeaderSimple;

/* loaded from: classes9.dex */
public final class ScreenQrCodeBinding implements ViewBinding {
    public final LinearLayout cameraErrorContainer;
    public final PreviewView cameraPreview;
    public final CardView cameraPreviewContainer;
    public final HeaderSimple header;
    public final SwipeRefreshLayout loading;
    public final FrameLayout overlayContainer;
    private final RelativeLayout rootView;

    private ScreenQrCodeBinding(RelativeLayout relativeLayout, LinearLayout linearLayout, PreviewView previewView, CardView cardView, HeaderSimple headerSimple, SwipeRefreshLayout swipeRefreshLayout, FrameLayout frameLayout) {
        this.rootView = relativeLayout;
        this.cameraErrorContainer = linearLayout;
        this.cameraPreview = previewView;
        this.cameraPreviewContainer = cardView;
        this.header = headerSimple;
        this.loading = swipeRefreshLayout;
        this.overlayContainer = frameLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ScreenQrCodeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenQrCodeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_qr_code, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenQrCodeBinding bind(View view) {
        int i = R.id.cameraErrorContainer;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.cameraPreview;
            PreviewView previewView = (PreviewView) ViewBindings.findChildViewById(view, i);
            if (previewView != null) {
                i = R.id.cameraPreviewContainer;
                CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                if (cardView != null) {
                    i = R.id.header;
                    HeaderSimple headerSimple = (HeaderSimple) ViewBindings.findChildViewById(view, i);
                    if (headerSimple != null) {
                        i = R.id.loading;
                        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) ViewBindings.findChildViewById(view, i);
                        if (swipeRefreshLayout != null) {
                            i = R.id.overlayContainer;
                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                            if (frameLayout != null) {
                                return new ScreenQrCodeBinding((RelativeLayout) view, linearLayout, previewView, cardView, headerSimple, swipeRefreshLayout, frameLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
