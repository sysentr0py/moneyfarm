package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class ScreenProductIntroPerformanceBottomSheetSourceItemBinding implements ViewBinding {
    public final TextView performanceBottomSheetTrackRecordSourceText;
    public final TextView performanceBottomSheetTrackRecordSourceTitle;
    private final LinearLayout rootView;

    private ScreenProductIntroPerformanceBottomSheetSourceItemBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.performanceBottomSheetTrackRecordSourceText = textView;
        this.performanceBottomSheetTrackRecordSourceTitle = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenProductIntroPerformanceBottomSheetSourceItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenProductIntroPerformanceBottomSheetSourceItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_product_intro_performance_bottom_sheet_source_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenProductIntroPerformanceBottomSheetSourceItemBinding bind(View view) {
        int i = R.id.performance_bottom_sheet_track_record_source_text;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.performance_bottom_sheet_track_record_source_title;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                return new ScreenProductIntroPerformanceBottomSheetSourceItemBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
