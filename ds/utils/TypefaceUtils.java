package com.moneyfarm.ds.utils;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.exifinterface.media.ExifInterface;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TypefaceUtils.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/ds/utils/TypefaceUtils;", "", "<init>", "()V", "Companion", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TypefaceUtils {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: TypefaceUtils.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\b\u001a\u00020\tJ7\u0010\n\u001a\u0004\u0018\u0001H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u0001H\u000bH\u0002¢\u0006\u0002\u0010\u000eJ5\u0010\n\u001a\u0004\u0018\u0001H\u000b\"\b\b\u0000\u0010\u000b*\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u0001H\u000b¢\u0006\u0002\u0010\u0011J&\u0010\n\u001a\u0004\u0018\u00010\u00122\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012J&\u0010\n\u001a\u0004\u0018\u00010\u00142\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/ds/utils/TypefaceUtils$Companion;", "", "<init>", "()V", "getTypeface", "Landroid/graphics/Typeface;", "context", "Landroid/content/Context;", "fontRes", "", "setTypeface", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/widget/TextView;", "textView", "(Landroid/content/Context;ILandroid/widget/TextView;)Landroid/widget/TextView;", "Landroid/graphics/Paint;", "paint", "(Landroid/content/Context;ILandroid/graphics/Paint;)Landroid/graphics/Paint;", "Landroid/view/MenuItem;", "menuItem", "Landroid/view/View;", "view", "CustomTypefaceSpan", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Typeface getTypeface(Context context, int fontRes) {
            if (context == null) {
                return null;
            }
            return ResourcesCompat.getFont(context, fontRes);
        }

        private final <T extends TextView> T setTypeface(Context context, int fontRes, T textView) {
            if (context != null) {
                Typeface typeface = getTypeface(context, fontRes);
                if (textView != null && typeface != null) {
                    textView.setTypeface(typeface);
                }
            }
            return textView;
        }

        public final <T extends Paint> T setTypeface(Context context, int fontRes, T paint) {
            if (context != null) {
                Typeface typeface = getTypeface(context, fontRes);
                if (paint != null && typeface != null) {
                    paint.setTypeface(typeface);
                }
            }
            return paint;
        }

        public final MenuItem setTypeface(Context context, int fontRes, MenuItem menuItem) {
            if (context != null) {
                Typeface typeface = getTypeface(context, fontRes);
                if (menuItem != null && typeface != null) {
                    SpannableString spannableString = new SpannableString(menuItem.getTitle());
                    spannableString.setSpan(new CustomTypefaceSpan("", typeface), 0, spannableString.length(), 18);
                    menuItem.setTitle(spannableString);
                }
            }
            return menuItem;
        }

        public final View setTypeface(Context context, int fontRes, View view) {
            if (context != null && view != null) {
                if (view instanceof TextView) {
                    setTypeface(context, fontRes, (int) view);
                    return view;
                }
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                int childCount = viewGroup != null ? viewGroup.getChildCount() : 0;
                for (int i = 0; i < childCount; i++) {
                    setTypeface(context, fontRes, ((ViewGroup) view).getChildAt(i));
                }
            }
            return view;
        }

        /* compiled from: TypefaceUtils.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\fH\u0016J\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005H\u0002R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/ds/utils/TypefaceUtils$Companion$CustomTypefaceSpan;", "Landroid/text/style/TypefaceSpan;", Device.JsonKeys.FAMILY, "", "type", "Landroid/graphics/Typeface;", "<init>", "(Ljava/lang/String;Landroid/graphics/Typeface;)V", "newType", "updateDrawState", "", "ds", "Landroid/text/TextPaint;", "updateMeasureState", "paint", "applyCustomTypeFace", "Landroid/graphics/Paint;", "tf", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static class CustomTypefaceSpan extends TypefaceSpan {
            public static final int $stable = 8;
            private final Typeface newType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CustomTypefaceSpan(String family, Typeface type) {
                super(family);
                Intrinsics.checkNotNullParameter(family, "family");
                Intrinsics.checkNotNullParameter(type, "type");
                this.newType = type;
            }

            @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                applyCustomTypeFace(ds, this.newType);
            }

            @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
            public void updateMeasureState(TextPaint paint) {
                Intrinsics.checkNotNullParameter(paint, "paint");
                applyCustomTypeFace(paint, this.newType);
            }

            private final void applyCustomTypeFace(Paint paint, Typeface tf) {
                Typeface typeface = paint.getTypeface();
                int style = (typeface != null ? typeface.getStyle() : 0) & (~tf.getStyle());
                if ((style & 1) != 0) {
                    paint.setFakeBoldText(true);
                }
                if ((style & 2) != 0) {
                    paint.setTextSkewX(-0.25f);
                }
                paint.setTypeface(tf);
            }
        }
    }
}
