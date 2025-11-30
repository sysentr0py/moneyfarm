package com.moneyfarm.domain.repository;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.Success;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.report.ExAnteReportEntity;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: ReportRepository.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\"\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u00032\u0006\u0010\u000b\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\"\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\u00032\u0006\u0010\u000e\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/repository/ReportRepository;", "", "createExAnteReport", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/report/ExAnteReportEntity;", "orderId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acceptExAnteReport", "Lcom/moneyfarm/domain/entities/Success;", "documentId", "downloadFileByUrl", "Ljava/io/InputStream;", "url", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface ReportRepository {
    Object acceptExAnteReport(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation);

    Object createExAnteReport(String str, Continuation<? super Either<? extends MfErrorEntity, ExAnteReportEntity>> continuation);

    Object downloadFileByUrl(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends InputStream>> continuation);
}
