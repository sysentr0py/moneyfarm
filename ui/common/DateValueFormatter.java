package com.moneyfarm.ui.common;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.moneyfarm.i18n.MfStringUtils;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: AbsLinearChart.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/ui/common/DateValueFormatter;", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "months", "", "<init>", "(I)V", "getFormattedValue", "", "value", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class DateValueFormatter extends ValueFormatter {
    public static final int $stable = 8;
    private final int months;

    public DateValueFormatter() {
        this(0, 1, null);
    }

    public DateValueFormatter(int i) {
        this.months = i;
    }

    public /* synthetic */ DateValueFormatter(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i);
    }

    @Override // com.github.mikephil.charting.formatter.ValueFormatter
    public String getFormattedValue(float value) {
        String formatDateLongYear;
        int i = this.months;
        if (i < 0) {
            formatDateLongYear = null;
        } else if (i < 3) {
            formatDateLongYear = MfStringUtils.INSTANCE.formatDateShortMonthDay(new Date(value));
        } else if (i < 8) {
            formatDateLongYear = MfStringUtils.INSTANCE.formatDateShortMonth(new Date(value));
        } else if (i < 36) {
            formatDateLongYear = MfStringUtils.INSTANCE.formatDateShortMonthYear(new Date(value));
        } else {
            formatDateLongYear = MfStringUtils.INSTANCE.formatDateLongYear(new Date(value));
        }
        return formatDateLongYear == null ? "" : formatDateLongYear;
    }
}
