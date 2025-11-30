package com.moneyfarm.data.repositories;

import androidx.autofill.HintConstants;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.ApiExceptionMapper;
import com.moneyfarm.data.mappers.appointment.AppointmentCategoryMapper;
import com.moneyfarm.data.mappers.appointment.AppointmentMapper;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.cache.CacheService;
import com.moneyfarm.domain.entities.Success;
import com.moneyfarm.domain.entities.appointment.AppointmentCategoryEntity;
import com.moneyfarm.domain.entities.appointment.AppointmentEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.http.RetryPolicy;
import com.moneyfarm.domain.reporting.ErrorTracker;
import com.moneyfarm.domain.repository.AppointmentRepository;
import com.moneyfarm.domain.repository.BaseRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppointmentRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0010H\u0096@¢\u0006\u0002\u0010\u0014JB\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00160\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u001cJ\"\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001e0\u00102\u0006\u0010\u001f\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010 J6\u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00120\u00102\n\u0010\"\u001a\u00060#j\u0002`$2\b\u0010%\u001a\u0004\u0018\u00010\u0016H\u0096@¢\u0006\u0002\u0010&J*\u0010'\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00120\u00102\b\u0010%\u001a\u0004\u0018\u00010\u0016H\u0096@¢\u0006\u0002\u0010 J.\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001e0\u00102\b\u0010%\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016H\u0096@¢\u0006\u0002\u0010*JJ\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u0002H,0\u0010\"\b\b\u0000\u0010,*\u00020-2\u0006\u0010.\u001a\u00020/2\u001c\u00100\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H,02\u0012\u0006\u0012\u0004\u0018\u00010-01H\u0096A¢\u0006\u0002\u00103Jh\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u0002H,0\u0010\"\b\b\u0000\u0010,*\u00020-2\u0006\u00105\u001a\u0002062\u0006\u0010.\u001a\u00020/2\u0006\u00107\u001a\u00020\u00162\f\u00108\u001a\b\u0012\u0004\u0012\u0002H,092\u001c\u00100\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H,02\u0012\u0006\u0012\u0004\u0018\u00010-01H\u0096A¢\u0006\u0002\u0010:R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/moneyfarm/data/repositories/AppointmentRepositoryImpl;", "Lcom/moneyfarm/domain/repository/AppointmentRepository;", "Lcom/moneyfarm/domain/repository/BaseRepository;", "apiExceptionMapper", "Lcom/moneyfarm/data/mappers/ApiExceptionMapper;", "errorTracker", "Lcom/moneyfarm/domain/reporting/ErrorTracker;", "mfClientManager", "Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "appointmentMapper", "Lcom/moneyfarm/data/mappers/appointment/AppointmentMapper;", "appointmentCategoryMapper", "Lcom/moneyfarm/data/mappers/appointment/AppointmentCategoryMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/ApiExceptionMapper;Lcom/moneyfarm/domain/reporting/ErrorTracker;Lcom/moneyfarm/data/http/MfClientManagerDelegate;Lcom/moneyfarm/data/mappers/appointment/AppointmentMapper;Lcom/moneyfarm/data/mappers/appointment/AppointmentCategoryMapper;)V", "getAppointments", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bookAppointment", "", "categoryId", "type", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "timeSlot", "reason", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAppointment", "Lcom/moneyfarm/domain/entities/Success;", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAppointmentsAvailability", "epochTime", "", "Lcom/moneyfarm/domain/entities/DateTime;", "category", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAppointmentsCategories", "Lcom/moneyfarm/domain/entities/appointment/AppointmentCategoryEntity;", "bookImmediateCallback", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleApiCall", "OutPut", "", "retryPolicy", "Lcom/moneyfarm/domain/http/RetryPolicy;", "apiCallBlock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/moneyfarm/domain/http/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCachedApiCall", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "cacheKey", "cacheService", "Lcom/moneyfarm/domain/cache/CacheService;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/http/RetryPolicy;Ljava/lang/String;Lcom/moneyfarm/domain/cache/CacheService;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class AppointmentRepositoryImpl implements AppointmentRepository, BaseRepository {
    private final /* synthetic */ BaseRepositoryImpl $$delegate_0;
    private final AppointmentCategoryMapper appointmentCategoryMapper;
    private final AppointmentMapper appointmentMapper;
    private final MfClientManagerDelegate mfClientManager;

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleApiCall(RetryPolicy retryPolicy, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleApiCall(retryPolicy, function1, continuation);
    }

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleCachedApiCall(CachePolicy cachePolicy, RetryPolicy retryPolicy, String str, CacheService<OutPut> cacheService, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleCachedApiCall(cachePolicy, retryPolicy, str, cacheService, function1, continuation);
    }

    public AppointmentRepositoryImpl(ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker, MfClientManagerDelegate mfClientManager, AppointmentMapper appointmentMapper, AppointmentCategoryMapper appointmentCategoryMapper) {
        Intrinsics.checkNotNullParameter(apiExceptionMapper, "apiExceptionMapper");
        Intrinsics.checkNotNullParameter(errorTracker, "errorTracker");
        Intrinsics.checkNotNullParameter(mfClientManager, "mfClientManager");
        Intrinsics.checkNotNullParameter(appointmentMapper, "appointmentMapper");
        Intrinsics.checkNotNullParameter(appointmentCategoryMapper, "appointmentCategoryMapper");
        this.$$delegate_0 = new BaseRepositoryImpl(apiExceptionMapper, errorTracker);
        this.mfClientManager = mfClientManager;
        this.appointmentMapper = appointmentMapper;
        this.appointmentCategoryMapper = appointmentCategoryMapper;
    }

    @Override // com.moneyfarm.domain.repository.AppointmentRepository
    public Object getAppointments(Continuation<? super Either<? extends MfErrorEntity, ? extends List<AppointmentEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new AppointmentRepositoryImpl$getAppointments$2(this, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.AppointmentRepository
    public Object bookAppointment(String str, String str2, String str3, String str4, String str5, Continuation<? super Either<? extends MfErrorEntity, String>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new AppointmentRepositoryImpl$bookAppointment$2(this, str, str2, str3, str4, str5, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.AppointmentRepository
    public Object deleteAppointment(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new AppointmentRepositoryImpl$deleteAppointment$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.AppointmentRepository
    public Object getAppointmentsAvailability(long j, String str, Continuation<? super Either<? extends MfErrorEntity, ? extends List<String>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new AppointmentRepositoryImpl$getAppointmentsAvailability$2(this, j, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.AppointmentRepository
    public Object getAppointmentsCategories(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends List<AppointmentCategoryEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new AppointmentRepositoryImpl$getAppointmentsCategories$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.AppointmentRepository
    public Object bookImmediateCallback(String str, String str2, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new AppointmentRepositoryImpl$bookImmediateCallback$2(this, str, str2, null), continuation, 1, null);
    }
}
