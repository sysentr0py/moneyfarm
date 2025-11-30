package com.moneyfarm.sections.instrument.trading.instrumentDetail.expire;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.datepicker.CalendarConstraints;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.InputBaseField;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: InstrumentDetailExpireOrderFragment.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/moneyfarm/sections/instrument/trading/instrumentDetail/expire/InstrumentDetailExpireOrderFragment$DatePicker$2$1$1", "Lcom/moneyfarm/ui/InputBaseField;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentDetailExpireOrderFragment$DatePicker$2$1$1 extends InputBaseField {
    /* JADX INFO: Access modifiers changed from: package-private */
    public InstrumentDetailExpireOrderFragment$DatePicker$2$1$1(SmithersContext smithersContext, Context context, final FragmentManager fragmentManager, final Date date, final CalendarConstraints calendarConstraints, final String str, final Function1<? super Date, Unit> function1) {
        super(context, null, 0, 6, null);
        InputBaseField.setStateIcon$default(this, HugeIcons.INSTANCE.getIcon("calendar-03"), 0, 2, null);
        setHintText(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13243getCommonFieldDateHintDDMMYYYYJxLJQgU(), new MfSParam[0]));
        getInput().setInputType(0);
        getInput().setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$DatePicker$2$1$1$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InstrumentDetailExpireOrderFragment.access$DatePicker$showPicker(FragmentManager.this, date, calendarConstraints, str, function1);
            }
        });
        setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$DatePicker$2$1$1$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InstrumentDetailExpireOrderFragment.access$DatePicker$showPicker(FragmentManager.this, date, calendarConstraints, str, function1);
            }
        });
    }
}
