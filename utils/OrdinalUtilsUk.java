package com.moneyfarm.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;

/* compiled from: OrdinalUtils.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/moneyfarm/utils/OrdinalUtilsUk;", "Lcom/moneyfarm/utils/OrdinalUtils;", "<init>", "()V", "asOrdinal", "", "number", "", "utils_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
final class OrdinalUtilsUk implements OrdinalUtils {
    @Override // com.moneyfarm.utils.OrdinalUtils
    public String asOrdinal(int number) {
        int abs = Math.abs(number);
        int i = abs % 100;
        String str = "th";
        if (11 > i || i >= 14) {
            int i2 = abs % 10;
            if (i2 == 1) {
                str = "st";
            } else if (i2 == 2) {
                str = "nd";
            } else if (i2 == 3) {
                str = "rd";
            }
        }
        return number + str;
    }
}
