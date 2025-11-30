package com.moneyfarm.data.mappers.user.taxRelief;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.user.taxRelief.TaxReliefResponse;
import com.moneyfarm.data.utils.MfDateUtils;
import com.moneyfarm.domain.entities.user.taxRelief.TaxReliefDocument;
import com.moneyfarm.domain.entities.user.taxRelief.TaxReliefDocumentStatus;
import com.moneyfarm.domain.entities.user.taxRelief.TaxReliefDocumentType;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: TaxReliefMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/user/taxRelief/TaxReliefMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/user/taxRelief/TaxReliefResponse;", "Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocument;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TaxReliefMapper implements Mapper<TaxReliefResponse, TaxReliefDocument> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public TaxReliefDocument mapFrom(TaxReliefResponse from) {
        TaxReliefDocumentType taxReliefDocumentType;
        TaxReliefDocumentStatus taxReliefDocumentStatus;
        Intrinsics.checkNotNullParameter(from, "from");
        String id = from.getId();
        String status = from.getStatus();
        TaxReliefDocumentStatus[] values = TaxReliefDocumentStatus.values();
        int length = values.length;
        int i = 0;
        while (true) {
            taxReliefDocumentType = null;
            if (i >= length) {
                taxReliefDocumentStatus = null;
                break;
            }
            taxReliefDocumentStatus = values[i];
            TaxReliefDocumentStatus taxReliefDocumentStatus2 = taxReliefDocumentStatus;
            if (status != null && StringsKt.equals(status, taxReliefDocumentStatus2.getKey(), true)) {
                break;
            }
            i++;
        }
        TaxReliefDocumentStatus taxReliefDocumentStatus3 = taxReliefDocumentStatus;
        if (taxReliefDocumentStatus3 == null) {
            taxReliefDocumentStatus3 = TaxReliefDocumentStatus.INVALID;
        }
        int i2 = 0;
        TaxReliefDocumentStatus taxReliefDocumentStatus4 = taxReliefDocumentStatus3;
        String taxResidence = from.getTaxResidence();
        Long parseServerTimestampToLong = MfDateUtils.INSTANCE.parseServerTimestampToLong(from.getExpirationDate());
        String documentType = from.getDocumentType();
        TaxReliefDocumentType[] values2 = TaxReliefDocumentType.values();
        int length2 = values2.length;
        while (true) {
            if (i2 >= length2) {
                break;
            }
            TaxReliefDocumentType taxReliefDocumentType2 = values2[i2];
            TaxReliefDocumentType taxReliefDocumentType3 = taxReliefDocumentType2;
            if (documentType != null && StringsKt.equals(documentType, taxReliefDocumentType3.getKey(), true)) {
                taxReliefDocumentType = taxReliefDocumentType2;
                break;
            }
            i2++;
        }
        TaxReliefDocumentType taxReliefDocumentType4 = taxReliefDocumentType;
        if (taxReliefDocumentType4 == null) {
            taxReliefDocumentType4 = TaxReliefDocumentType.INVALID;
        }
        return new TaxReliefDocument(id, taxReliefDocumentStatus4, taxResidence, parseServerTimestampToLong, taxReliefDocumentType4, from.getDocumentId());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public TaxReliefResponse mapTo(TaxReliefDocument to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalArgumentException("This mapping is not supported");
    }
}
