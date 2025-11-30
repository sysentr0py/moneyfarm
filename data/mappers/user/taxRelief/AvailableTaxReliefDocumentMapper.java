package com.moneyfarm.data.mappers.user.taxRelief;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.user.taxRelief.AvailableTaxReliefDocument;
import com.moneyfarm.domain.entities.user.taxRelief.TaxReliefDocumentType;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: AvailableTaxReliefDocumentMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/user/taxRelief/AvailableTaxReliefDocumentMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/user/taxRelief/AvailableTaxReliefDocument;", "Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentType;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class AvailableTaxReliefDocumentMapper implements Mapper<AvailableTaxReliefDocument, TaxReliefDocumentType> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public TaxReliefDocumentType mapFrom(AvailableTaxReliefDocument from) {
        TaxReliefDocumentType taxReliefDocumentType;
        Intrinsics.checkNotNullParameter(from, "from");
        String documentType = from.getDocumentType();
        TaxReliefDocumentType[] values = TaxReliefDocumentType.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                taxReliefDocumentType = null;
                break;
            }
            taxReliefDocumentType = values[i];
            TaxReliefDocumentType taxReliefDocumentType2 = taxReliefDocumentType;
            if (documentType != null && StringsKt.equals(documentType, taxReliefDocumentType2.getKey(), true)) {
                break;
            }
            i++;
        }
        TaxReliefDocumentType taxReliefDocumentType3 = taxReliefDocumentType;
        return taxReliefDocumentType3 == null ? TaxReliefDocumentType.INVALID : taxReliefDocumentType3;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public AvailableTaxReliefDocument mapTo(TaxReliefDocumentType to) {
        Intrinsics.checkNotNullParameter(to, "to");
        return new AvailableTaxReliefDocument(to.getKey());
    }
}
