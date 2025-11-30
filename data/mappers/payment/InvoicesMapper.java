package com.moneyfarm.data.mappers.payment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.Invoice;
import com.moneyfarm.data.legacy.InvoiceDiscrepancy;
import com.moneyfarm.domain.entities.payment.InvoiceEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InvoicesMapper.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002 \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002\u0012\u0004\u0012\u00020\u00060\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\t\u001a\u00020\u00062\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002H\u0016J\"\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00022\u0006\u0010\f\u001a\u00020\u0006H\u0016¨\u0006\r"}, d2 = {"Lcom/moneyfarm/data/mappers/payment/InvoicesMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lkotlin/Pair;", "Lcom/moneyfarm/data/legacy/Invoice;", "", "Lcom/moneyfarm/data/legacy/InvoiceDiscrepancy;", "Lcom/moneyfarm/domain/entities/payment/InvoiceEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InvoicesMapper implements Mapper<Pair<? extends Invoice, ? extends List<? extends InvoiceDiscrepancy>>, InvoiceEntity> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public /* bridge */ /* synthetic */ InvoiceEntity mapFrom(Pair<? extends Invoice, ? extends List<? extends InvoiceDiscrepancy>> pair) {
        return mapFrom2((Pair<Invoice, ? extends List<InvoiceDiscrepancy>>) pair);
    }

    /* renamed from: mapFrom, reason: avoid collision after fix types in other method */
    public InvoiceEntity mapFrom2(Pair<Invoice, ? extends List<InvoiceDiscrepancy>> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        Invoice component1 = from.component1();
        List<InvoiceDiscrepancy> component2 = from.component2();
        long id = component1.getId();
        BigDecimal amountToPay = component1.getAmountToPay();
        String currency = component1.getCurrency();
        String issuedAt = component1.getIssuedAt();
        ArrayList arrayList = new ArrayList();
        for (Object obj : component2) {
            if (((InvoiceDiscrepancy) obj).getInvoiceId() == component1.getId()) {
                arrayList.add(obj);
            }
        }
        ArrayList<InvoiceDiscrepancy> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (InvoiceDiscrepancy invoiceDiscrepancy : arrayList2) {
            arrayList3.add(new InvoiceEntity.Discrepancy(invoiceDiscrepancy.getId(), invoiceDiscrepancy.getInvoiceId(), invoiceDiscrepancy.getAmountToPay(), invoiceDiscrepancy.getCurrency(), invoiceDiscrepancy.getIssuedAt()));
        }
        return new InvoiceEntity(id, amountToPay, currency, issuedAt, arrayList3);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Pair<Invoice, List<InvoiceDiscrepancy>> mapTo(InvoiceEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalStateException("Not supported");
    }
}
