package com.moneyfarm.domain.repository;

import androidx.autofill.HintConstants;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.Success;
import com.moneyfarm.domain.entities.appointment.AppointmentCategoryEntity;
import com.moneyfarm.domain.entities.appointment.AppointmentEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: AppointmentRepository.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H¦@¢\u0006\u0002\u0010\u0007JB\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH¦@¢\u0006\u0002\u0010\u000fJ\"\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110\u00032\u0006\u0010\u0012\u001a\u00020\tH¦@¢\u0006\u0002\u0010\u0013J6\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\u00032\n\u0010\u0015\u001a\u00060\u0016j\u0002`\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0002\u0010\u0019J,\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00050\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0002\u0010\u0013J.\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0002\u0010\u001d¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/repository/AppointmentRepository;", "", "getAppointments", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bookAppointment", "", "categoryId", "type", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "timeSlot", "reason", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAppointment", "Lcom/moneyfarm/domain/entities/Success;", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAppointmentsAvailability", "epochTime", "", "Lcom/moneyfarm/domain/entities/DateTime;", "category", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAppointmentsCategories", "Lcom/moneyfarm/domain/entities/appointment/AppointmentCategoryEntity;", "bookImmediateCallback", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface AppointmentRepository {
    Object bookAppointment(String str, String str2, String str3, String str4, String str5, Continuation<? super Either<? extends MfErrorEntity, String>> continuation);

    Object bookImmediateCallback(String str, String str2, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation);

    Object deleteAppointment(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation);

    Object getAppointments(Continuation<? super Either<? extends MfErrorEntity, ? extends List<AppointmentEntity>>> continuation);

    Object getAppointmentsAvailability(long j, String str, Continuation<? super Either<? extends MfErrorEntity, ? extends List<String>>> continuation);

    Object getAppointmentsCategories(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends List<AppointmentCategoryEntity>>> continuation);

    /* compiled from: AppointmentRepository.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getAppointmentsCategories$default(AppointmentRepository appointmentRepository, String str, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAppointmentsCategories");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return appointmentRepository.getAppointmentsCategories(str, continuation);
    }
}
