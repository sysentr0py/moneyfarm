package com.moneyfarm.data.mappers.user;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.user.IdentificationDocument;
import com.moneyfarm.domain.entities.user.IdentificationDocumentEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IdentificationDocumentTypeMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/user/IdentificationDocumentTypeMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Type;", "Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$Type;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class IdentificationDocumentTypeMapper implements Mapper<IdentificationDocument.Type, IdentificationDocumentEntity.Type> {

    /* compiled from: IdentificationDocumentTypeMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[IdentificationDocument.Type.values().length];
            try {
                iArr[IdentificationDocument.Type.IdCard.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IdentificationDocument.Type.FiscalCode.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IdentificationDocument.Type.Passport.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IdentificationDocument.Type.DrivingLicense.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IdentificationDocument.Type.ProofOfAddress.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[IdentificationDocument.Type.IdentificationDocument.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[IdentificationDocumentEntity.Type.values().length];
            try {
                iArr2[IdentificationDocumentEntity.Type.IdCard.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[IdentificationDocumentEntity.Type.FiscalCode.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[IdentificationDocumentEntity.Type.Passport.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[IdentificationDocumentEntity.Type.DrivingLicense.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[IdentificationDocumentEntity.Type.ProofOfAddress.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[IdentificationDocumentEntity.Type.IdentificationDocument.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public IdentificationDocumentEntity.Type mapFrom(IdentificationDocument.Type from) {
        Intrinsics.checkNotNullParameter(from, "from");
        switch (WhenMappings.$EnumSwitchMapping$0[from.ordinal()]) {
            case 1:
                return IdentificationDocumentEntity.Type.IdCard;
            case 2:
                return IdentificationDocumentEntity.Type.FiscalCode;
            case 3:
                return IdentificationDocumentEntity.Type.Passport;
            case 4:
                return IdentificationDocumentEntity.Type.DrivingLicense;
            case 5:
                return IdentificationDocumentEntity.Type.ProofOfAddress;
            case 6:
                return IdentificationDocumentEntity.Type.IdentificationDocument;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public IdentificationDocument.Type mapTo(IdentificationDocumentEntity.Type to) {
        Intrinsics.checkNotNullParameter(to, "to");
        switch (WhenMappings.$EnumSwitchMapping$1[to.ordinal()]) {
            case 1:
                return IdentificationDocument.Type.IdCard;
            case 2:
                return IdentificationDocument.Type.FiscalCode;
            case 3:
                return IdentificationDocument.Type.Passport;
            case 4:
                return IdentificationDocument.Type.DrivingLicense;
            case 5:
                return IdentificationDocument.Type.ProofOfAddress;
            case 6:
                return IdentificationDocument.Type.IdentificationDocument;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
