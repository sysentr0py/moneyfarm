package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.appointment.AppointmentCategoryMapper;
import com.moneyfarm.data.publicApi.AppointmentCategories;
import com.moneyfarm.domain.entities.appointment.AppointmentCategoryEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: AppointmentRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/appointment/AppointmentCategoryEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.AppointmentRepositoryImpl$getAppointmentsCategories$2", f = "AppointmentRepositoryImpl.kt", i = {}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class AppointmentRepositoryImpl$getAppointmentsCategories$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends AppointmentCategoryEntity>>, Object> {
    final /* synthetic */ String $category;
    int label;
    final /* synthetic */ AppointmentRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppointmentRepositoryImpl$getAppointmentsCategories$2(AppointmentRepositoryImpl appointmentRepositoryImpl, String str, Continuation<? super AppointmentRepositoryImpl$getAppointmentsCategories$2> continuation) {
        super(1, continuation);
        this.this$0 = appointmentRepositoryImpl;
        this.$category = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AppointmentRepositoryImpl$getAppointmentsCategories$2(this.this$0, this.$category, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends AppointmentCategoryEntity>> continuation) {
        return invoke2((Continuation<? super List<AppointmentCategoryEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<AppointmentCategoryEntity>> continuation) {
        return ((AppointmentRepositoryImpl$getAppointmentsCategories$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        AppointmentCategoryMapper appointmentCategoryMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.label = 1;
            obj = mfClientManagerDelegate.getAppointmentsCategories(this.$category, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List<AppointmentCategories.Category> items = ((AppointmentCategories) obj).getItems();
        appointmentCategoryMapper = this.this$0.appointmentCategoryMapper;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(appointmentCategoryMapper.mapFrom((AppointmentCategories.Category) it.next()));
        }
        return arrayList;
    }
}
