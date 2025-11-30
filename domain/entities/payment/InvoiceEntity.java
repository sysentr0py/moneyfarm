package com.moneyfarm.domain.entities.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.repositories.ForeignTaxFormRepositoryImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InvoiceEntity.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0001\u0018B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0017\u001a\u00020\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/InvoiceEntity;", "", "id", "", "amountToPay", "", "currency", "", "issuedAt", "discrepancies", "", "Lcom/moneyfarm/domain/entities/payment/InvoiceEntity$Discrepancy;", "<init>", "(JLjava/lang/Number;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()J", "getAmountToPay", "()Ljava/lang/Number;", "getCurrency", "()Ljava/lang/String;", "getIssuedAt", "getDiscrepancies", "()Ljava/util/List;", "getFilename", "Discrepancy", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InvoiceEntity {
    private final Number amountToPay;
    private final String currency;
    private final List<Discrepancy> discrepancies;
    private final long id;
    private final String issuedAt;

    public InvoiceEntity(long j, Number amountToPay, String currency, String issuedAt, List<Discrepancy> discrepancies) {
        Intrinsics.checkNotNullParameter(amountToPay, "amountToPay");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(issuedAt, "issuedAt");
        Intrinsics.checkNotNullParameter(discrepancies, "discrepancies");
        this.id = j;
        this.amountToPay = amountToPay;
        this.currency = currency;
        this.issuedAt = issuedAt;
        this.discrepancies = discrepancies;
    }

    public final Number getAmountToPay() {
        return this.amountToPay;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final List<Discrepancy> getDiscrepancies() {
        return this.discrepancies;
    }

    public final long getId() {
        return this.id;
    }

    public final String getIssuedAt() {
        return this.issuedAt;
    }

    public final String getFilename() {
        return "Invoice_" + this.id + ForeignTaxFormRepositoryImpl.W8_BEN_FILE_EXTENSION;
    }

    /* compiled from: InvoiceEntity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0014\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/InvoiceEntity$Discrepancy;", "", "id", "", "invoiceId", "amountToPay", "", "currency", "", "issuedAt", "<init>", "(JJLjava/lang/Number;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()J", "getInvoiceId", "getAmountToPay", "()Ljava/lang/Number;", "getCurrency", "()Ljava/lang/String;", "getIssuedAt", "getFilename", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Discrepancy {
        private final Number amountToPay;
        private final String currency;
        private final long id;
        private final long invoiceId;
        private final String issuedAt;

        public Discrepancy(long j, long j2, Number amountToPay, String currency, String issuedAt) {
            Intrinsics.checkNotNullParameter(amountToPay, "amountToPay");
            Intrinsics.checkNotNullParameter(currency, "currency");
            Intrinsics.checkNotNullParameter(issuedAt, "issuedAt");
            this.id = j;
            this.invoiceId = j2;
            this.amountToPay = amountToPay;
            this.currency = currency;
            this.issuedAt = issuedAt;
        }

        public final Number getAmountToPay() {
            return this.amountToPay;
        }

        public final String getCurrency() {
            return this.currency;
        }

        public final long getId() {
            return this.id;
        }

        public final long getInvoiceId() {
            return this.invoiceId;
        }

        public final String getIssuedAt() {
            return this.issuedAt;
        }

        public final String getFilename() {
            return "InvoiceDiscrepancy_" + this.invoiceId + "_" + this.id + ForeignTaxFormRepositoryImpl.W8_BEN_FILE_EXTENSION;
        }
    }
}
