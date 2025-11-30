package com.moneyfarm.sections.contacts.phoneAppointment;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.viewmodels.VMCellPhoneAppointment;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.text.lookup.StringLookupFactory;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PhoneAppointment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class PhoneAppointment$setup$1$bookAppointmentData$2$1$3 extends FunctionReferenceImpl implements Function1<VMCellPhoneAppointment.DayEntry, String> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public PhoneAppointment$setup$1$bookAppointmentData$2$1$3(Object obj) {
        super(1, obj, VMCellPhoneAppointment.class, StringLookupFactory.KEY_DATE, "date(Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$DayEntry;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(VMCellPhoneAppointment.DayEntry p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((VMCellPhoneAppointment) this.receiver).date(p0);
    }
}
