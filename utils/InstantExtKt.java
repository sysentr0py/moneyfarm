package com.moneyfarm.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstantExt.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toDateWithDefaultTimeZone", "Ljava/util/Date;", "Ljava/time/Instant;", "utils_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class InstantExtKt {
    public static final Date toDateWithDefaultTimeZone(Instant instant) {
        Intrinsics.checkNotNullParameter(instant, "<this>");
        Date from = Date.from(ZonedDateTime.ofInstant(instant, ZoneId.systemDefault()).toInstant());
        Intrinsics.checkNotNullExpressionValue(from, "let(...)");
        return from;
    }
}
