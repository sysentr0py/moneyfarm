package com.moneyfarm.ds.core;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.moneyfarm.ds.utils.ContextUIExtKt;
import com.moneyfarm.ds.utils.WindowInsetsCompatExt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EdgeToEdgeBottomSheetDialog.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0010\u001a\u00020\rH\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/ds/core/EdgeToEdgeBottomSheetDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "context", "Landroid/content/Context;", "theme", "", "edgeToEdgeContent", "", "<init>", "(Landroid/content/Context;IZ)V", "getEdgeToEdgeContent", "()Z", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onAttachedToWindow", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class EdgeToEdgeBottomSheetDialog extends BottomSheetDialog {
    public static final int $stable = 8;
    private final boolean edgeToEdgeContent;

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EdgeToEdgeBottomSheetDialog(Context context, int i, boolean z) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.edgeToEdgeContent = z;
    }

    public final boolean getEdgeToEdgeContent() {
        return this.edgeToEdgeContent;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        int defaultLightScrim;
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        WindowCompat.setDecorFitsSystemWindows(window, false);
        View findViewById = findViewById(R.id.container);
        if (findViewById == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        View findViewById2 = findViewById.findViewById(R.id.coordinator);
        if (findViewById2 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        View findViewById3 = findViewById2.findViewById(R.id.design_bottom_sheet);
        if (findViewById3 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById, new OnApplyWindowInsetsListener() { // from class: com.moneyfarm.ds.core.EdgeToEdgeBottomSheetDialog$$ExternalSyntheticLambda1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat onCreate$lambda$0;
                onCreate$lambda$0 = EdgeToEdgeBottomSheetDialog.onCreate$lambda$0(view, windowInsetsCompat);
                return onCreate$lambda$0;
            }
        });
        findViewById2.setFitsSystemWindows(false);
        if (!this.edgeToEdgeContent) {
            ViewCompat.setOnApplyWindowInsetsListener(findViewById3, new OnApplyWindowInsetsListener() { // from class: com.moneyfarm.ds.core.EdgeToEdgeBottomSheetDialog$$ExternalSyntheticLambda2
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    WindowInsetsCompat onCreate$lambda$1;
                    onCreate$lambda$1 = EdgeToEdgeBottomSheetDialog.onCreate$lambda$1(view, windowInsetsCompat);
                    return onCreate$lambda$1;
                }
            });
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean isDarkMode = ContextUIExtKt.isDarkMode(context);
        new WindowInsetsControllerCompat(window, window.getDecorView()).setAppearanceLightNavigationBars(!isDarkMode);
        if (Build.VERSION.SDK_INT >= 29) {
            window.setNavigationBarContrastEnforced(true);
            return;
        }
        if (!isDarkMode) {
            defaultLightScrim = EdgeToEdgeBottomSheetDialogKt.getDefaultLightScrim();
        } else {
            defaultLightScrim = Color.argb(128, 27, 27, 27);
        }
        window.setNavigationBarColor(defaultLightScrim);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat onCreate$lambda$0(View view, WindowInsetsCompat windowInsets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        Insets insets = windowInsets.getInsets(WindowInsetsCompatExt.INSTANCE.safeDrawingInsetsType());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        view.setPadding(0, insets.top, 0, view.getPaddingBottom());
        return windowInsets.inset(0, insets.top, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat onCreate$lambda$1(View view, WindowInsetsCompat windowInsets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        Insets insets = windowInsets.getInsets(WindowInsetsCompatExt.INSTANCE.safeDrawingInsetsType());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return WindowInsetsCompat.CONSUMED;
    }
}
