package com.moneyfarm.ds;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HugeIconsExtensions.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"fromCharacter", "Lcom/moneyfarm/ds/HugeIcons;", "Lcom/moneyfarm/ds/HugeIcons$Companion;", "char", "", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class HugeIconsExtensionsKt {
    public static final HugeIcons fromCharacter(HugeIcons.Companion companion, char c) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return new HugeIcons("custom_" + c, c);
    }
}
