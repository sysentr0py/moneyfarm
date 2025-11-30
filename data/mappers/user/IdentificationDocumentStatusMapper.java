package com.moneyfarm.data.mappers.user;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.user.IdentificationDocument;
import com.moneyfarm.domain.entities.user.IdentificationDocumentEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IdentificationDocumentStatusMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/user/IdentificationDocumentStatusMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Status;", "Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$Status;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class IdentificationDocumentStatusMapper implements Mapper<IdentificationDocument.Status, IdentificationDocumentEntity.Status> {

    /* compiled from: IdentificationDocumentStatusMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[IdentificationDocument.Status.values().length];
            try {
                iArr[IdentificationDocument.Status.ToValidate.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IdentificationDocument.Status.Validated.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IdentificationDocument.Status.Rejected.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IdentificationDocument.Status.Draft.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[IdentificationDocumentEntity.Status.values().length];
            try {
                iArr2[IdentificationDocumentEntity.Status.ToValidate.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[IdentificationDocumentEntity.Status.Validated.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[IdentificationDocumentEntity.Status.Rejected.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[IdentificationDocumentEntity.Status.Draft.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public IdentificationDocumentEntity.Status mapFrom(IdentificationDocument.Status from) {
        Intrinsics.checkNotNullParameter(from, "from");
        int i = WhenMappings.$EnumSwitchMapping$0[from.ordinal()];
        if (i == 1) {
            return IdentificationDocumentEntity.Status.ToValidate;
        }
        if (i == 2) {
            return IdentificationDocumentEntity.Status.Validated;
        }
        if (i == 3) {
            return IdentificationDocumentEntity.Status.Rejected;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return IdentificationDocumentEntity.Status.Draft;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public IdentificationDocument.Status mapTo(IdentificationDocumentEntity.Status to) {
        Intrinsics.checkNotNullParameter(to, "to");
        int i = WhenMappings.$EnumSwitchMapping$1[to.ordinal()];
        if (i == 1) {
            return IdentificationDocument.Status.ToValidate;
        }
        if (i == 2) {
            return IdentificationDocument.Status.Validated;
        }
        if (i == 3) {
            return IdentificationDocument.Status.Rejected;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return IdentificationDocument.Status.Draft;
    }
}
