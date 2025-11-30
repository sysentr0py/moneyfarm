package com.moneyfarm.core.utils;

import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.rudderstack.android.sdk.core.ReportManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: CustomizationUtils.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/core/utils/CustomizationUtils;", "", "<init>", "()V", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CustomizationUtils {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: CustomizationUtils.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bJ\"\u0010\t\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fJ\"\u0010\t\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fJ\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/core/utils/CustomizationUtils$Companion;", "", "<init>", "()V", "setViewTreeTextColor", "Landroid/view/View;", "view", "textColor", "", "setEnabled", "", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "", "alterAlpha", "menuItem", "Landroid/view/MenuItem;", "setAlphaSelector", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final View setViewTreeTextColor(View view, int textColor) {
            ViewGroup viewGroup;
            int childCount;
            if (view == null) {
                return null;
            }
            if (view instanceof TextView) {
                ((TextView) view).setTextColor(textColor);
                return view;
            }
            if ((view instanceof ViewGroup) && (childCount = (viewGroup = (ViewGroup) view).getChildCount()) >= 0) {
                int i = 0;
                while (true) {
                    setViewTreeTextColor(viewGroup.getChildAt(i), textColor);
                    if (i == childCount) {
                        break;
                    }
                    i++;
                }
            }
            return view;
        }

        public static /* synthetic */ void setEnabled$default(Companion companion, View view, boolean z, boolean z2, int i, Object obj) {
            if ((i & 4) != 0) {
                z2 = true;
            }
            companion.setEnabled(view, z, z2);
        }

        public final void setEnabled(View view, boolean enabled, boolean alterAlpha) {
            if (view == null) {
                return;
            }
            view.setEnabled(enabled);
            if (alterAlpha) {
                view.setAlpha(enabled ? 1.0f : 0.5f);
            }
        }

        public static /* synthetic */ void setEnabled$default(Companion companion, MenuItem menuItem, boolean z, boolean z2, int i, Object obj) {
            if ((i & 4) != 0) {
                z2 = true;
            }
            companion.setEnabled(menuItem, z, z2);
        }

        public final void setEnabled(MenuItem menuItem, boolean enabled, boolean alterAlpha) {
            Drawable icon;
            if (menuItem == null) {
                return;
            }
            menuItem.setEnabled(enabled);
            if (!alterAlpha || (icon = menuItem.getIcon()) == null) {
                return;
            }
            icon.setAlpha(enabled ? 255 : 127);
        }

        public final View setAlphaSelector(View view) {
            if (view == null) {
                return null;
            }
            final float alpha = view.getAlpha();
            final float f = 0.5f;
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.moneyfarm.core.utils.CustomizationUtils$Companion$$ExternalSyntheticLambda0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    boolean alphaSelector$lambda$0;
                    alphaSelector$lambda$0 = CustomizationUtils.Companion.setAlphaSelector$lambda$0(f, alpha, view2, motionEvent);
                    return alphaSelector$lambda$0;
                }
            });
            return view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean setAlphaSelector$lambda$0(float f, float f2, View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                view.setAlpha(f);
                return false;
            }
            if (action != 1 && action != 3) {
                return false;
            }
            view.setAlpha(f2);
            return false;
        }
    }
}
