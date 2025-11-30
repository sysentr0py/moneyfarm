package com.moneyfarm.domain.entities.report;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExAnteReportEntity.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/moneyfarm/domain/entities/report/ExAnteReportEntity;", "", "reportId", "", "pdfUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getReportId", "()Ljava/lang/String;", "getPdfUrl", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ExAnteReportEntity {
    private final String pdfUrl;
    private final String reportId;

    public ExAnteReportEntity(String reportId, String pdfUrl) {
        Intrinsics.checkNotNullParameter(reportId, "reportId");
        Intrinsics.checkNotNullParameter(pdfUrl, "pdfUrl");
        this.reportId = reportId;
        this.pdfUrl = pdfUrl;
    }

    public final String getPdfUrl() {
        return this.pdfUrl;
    }

    public final String getReportId() {
        return this.reportId;
    }
}
