package com.moneyfarm.data.mappers.lifeinsurance;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.lifeinsurance.LifeInsuranceResponse;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceResponseStatusMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/lifeinsurance/LifeInsuranceResponseStatusMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse$Status;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Status;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class LifeInsuranceResponseStatusMapper implements Mapper<LifeInsuranceResponse.Status, LifeInsuranceEntity.Status> {

    /* compiled from: LifeInsuranceResponseStatusMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[LifeInsuranceResponse.Status.values().length];
            try {
                iArr[LifeInsuranceResponse.Status.Draft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LifeInsuranceResponse.Status.ProposalFilled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LifeInsuranceResponse.Status.ProposalReady.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LifeInsuranceResponse.Status.ProposalRejected.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LifeInsuranceResponse.Status.ProposalNotEligible.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LifeInsuranceResponse.Status.ProposalEligible.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[LifeInsuranceResponse.Status.ApplicationDraft.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[LifeInsuranceResponse.Status.ApplicationReadyToSign.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[LifeInsuranceResponse.Status.ApplicationSigned.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[LifeInsuranceResponse.Status.ApplicationExpired.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[LifeInsuranceResponse.Status.PaymentCreated.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[LifeInsuranceResponse.Status.PaymentCompleted.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[LifeInsuranceResponse.Status.Converted.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[LifeInsuranceResponse.Status.Cancelled.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[LifeInsuranceEntity.Status.values().length];
            try {
                iArr2[LifeInsuranceEntity.Status.Draft.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[LifeInsuranceEntity.Status.ProposalFilled.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[LifeInsuranceEntity.Status.ProposalReady.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[LifeInsuranceEntity.Status.ProposalRejected.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[LifeInsuranceEntity.Status.ProposalNotEligible.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[LifeInsuranceEntity.Status.ProposalEligible.ordinal()] = 6;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[LifeInsuranceEntity.Status.ApplicationDraft.ordinal()] = 7;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[LifeInsuranceEntity.Status.ApplicationReadyToSign.ordinal()] = 8;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[LifeInsuranceEntity.Status.ApplicationSigned.ordinal()] = 9;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[LifeInsuranceEntity.Status.ApplicationExpired.ordinal()] = 10;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr2[LifeInsuranceEntity.Status.PaymentCreated.ordinal()] = 11;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr2[LifeInsuranceEntity.Status.PaymentCompleted.ordinal()] = 12;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr2[LifeInsuranceEntity.Status.Converted.ordinal()] = 13;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr2[LifeInsuranceEntity.Status.Cancelled.ordinal()] = 14;
            } catch (NoSuchFieldError unused28) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public LifeInsuranceEntity.Status mapFrom(LifeInsuranceResponse.Status from) {
        Intrinsics.checkNotNullParameter(from, "from");
        switch (WhenMappings.$EnumSwitchMapping$0[from.ordinal()]) {
            case 1:
                return LifeInsuranceEntity.Status.Draft;
            case 2:
                return LifeInsuranceEntity.Status.ProposalFilled;
            case 3:
                return LifeInsuranceEntity.Status.ProposalReady;
            case 4:
                return LifeInsuranceEntity.Status.ProposalRejected;
            case 5:
                return LifeInsuranceEntity.Status.ProposalNotEligible;
            case 6:
                return LifeInsuranceEntity.Status.ProposalEligible;
            case 7:
                return LifeInsuranceEntity.Status.ApplicationDraft;
            case 8:
                return LifeInsuranceEntity.Status.ApplicationReadyToSign;
            case 9:
                return LifeInsuranceEntity.Status.ApplicationSigned;
            case 10:
                return LifeInsuranceEntity.Status.ApplicationExpired;
            case 11:
                return LifeInsuranceEntity.Status.PaymentCreated;
            case 12:
                return LifeInsuranceEntity.Status.PaymentCompleted;
            case 13:
                return LifeInsuranceEntity.Status.Converted;
            case 14:
                return LifeInsuranceEntity.Status.Cancelled;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public LifeInsuranceResponse.Status mapTo(LifeInsuranceEntity.Status to) {
        Intrinsics.checkNotNullParameter(to, "to");
        switch (WhenMappings.$EnumSwitchMapping$1[to.ordinal()]) {
            case 1:
                return LifeInsuranceResponse.Status.Draft;
            case 2:
                return LifeInsuranceResponse.Status.ProposalFilled;
            case 3:
                return LifeInsuranceResponse.Status.ProposalReady;
            case 4:
                return LifeInsuranceResponse.Status.ProposalRejected;
            case 5:
                return LifeInsuranceResponse.Status.ProposalNotEligible;
            case 6:
                return LifeInsuranceResponse.Status.ProposalEligible;
            case 7:
                return LifeInsuranceResponse.Status.ApplicationDraft;
            case 8:
                return LifeInsuranceResponse.Status.ApplicationReadyToSign;
            case 9:
                return LifeInsuranceResponse.Status.ApplicationSigned;
            case 10:
                return LifeInsuranceResponse.Status.ApplicationExpired;
            case 11:
                return LifeInsuranceResponse.Status.PaymentCreated;
            case 12:
                return LifeInsuranceResponse.Status.PaymentCompleted;
            case 13:
                return LifeInsuranceResponse.Status.Converted;
            case 14:
                return LifeInsuranceResponse.Status.Cancelled;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
