package com.moneyfarm.sections.contacts;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.appointment.AppointmentEntity;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ContactUsBottomSheet.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class ContactUsBottomSheet$BottomSheetImpl$getContentView$1$1$1$2$1 extends FunctionReferenceImpl implements Function1<AppointmentEntity, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public ContactUsBottomSheet$BottomSheetImpl$getContentView$1$1$1$2$1(Object obj) {
        super(1, obj, ContactUsBottomSheet.BottomSheetImpl.class, "onDeleteRequest", "onDeleteRequest(Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AppointmentEntity appointmentEntity) {
        invoke2(appointmentEntity);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AppointmentEntity p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ContactUsBottomSheet.BottomSheetImpl) this.receiver).onDeleteRequest(p0);
    }
}
