package com.moneyfarm.sections.transferout.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferOutResultUIModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/transferout/model/TransferOutResultUIModel;", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "status", "Lcom/moneyfarm/sections/transferout/model/TransferOutResultStatus;", "<init>", "(DLcom/moneyfarm/sections/transferout/model/TransferOutResultStatus;)V", "getAmount", "()D", "getStatus", "()Lcom/moneyfarm/sections/transferout/model/TransferOutResultStatus;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class TransferOutResultUIModel {
    public static final int $stable = 0;
    private final double amount;
    private final TransferOutResultStatus status;

    public static /* synthetic */ TransferOutResultUIModel copy$default(TransferOutResultUIModel transferOutResultUIModel, double d, TransferOutResultStatus transferOutResultStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            d = transferOutResultUIModel.amount;
        }
        if ((i & 2) != 0) {
            transferOutResultStatus = transferOutResultUIModel.status;
        }
        return transferOutResultUIModel.copy(d, transferOutResultStatus);
    }

    /* renamed from: component1, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    /* renamed from: component2, reason: from getter */
    public final TransferOutResultStatus getStatus() {
        return this.status;
    }

    public final TransferOutResultUIModel copy(double amount, TransferOutResultStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new TransferOutResultUIModel(amount, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferOutResultUIModel)) {
            return false;
        }
        TransferOutResultUIModel transferOutResultUIModel = (TransferOutResultUIModel) other;
        return Double.compare(this.amount, transferOutResultUIModel.amount) == 0 && this.status == transferOutResultUIModel.status;
    }

    public int hashCode() {
        return (Double.hashCode(this.amount) * 31) + this.status.hashCode();
    }

    public String toString() {
        return "TransferOutResultUIModel(amount=" + this.amount + ", status=" + this.status + ")";
    }

    public TransferOutResultUIModel(double d, TransferOutResultStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.amount = d;
        this.status = status;
    }

    public final double getAmount() {
        return this.amount;
    }

    public final TransferOutResultStatus getStatus() {
        return this.status;
    }
}
