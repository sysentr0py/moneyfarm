package com.moneyfarm.ds.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.WindowInsetsCompat;
import kotlin.Metadata;

/* compiled from: WindowInsetsCompatExt.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/ds/utils/WindowInsetsCompatExt;", "", "<init>", "()V", "safeDrawingInsetsType", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class WindowInsetsCompatExt {
    public static final int $stable = 0;
    public static final WindowInsetsCompatExt INSTANCE = new WindowInsetsCompatExt();

    private WindowInsetsCompatExt() {
    }

    public final int safeDrawingInsetsType() {
        return WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime() | WindowInsetsCompat.Type.displayCutout();
    }
}
