package com.moneyfarm.data.mappers.transferisa;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.transferisa.TransferIsaResponse;
import com.moneyfarm.data.publicApi.transferisa.TransferIsaSource;
import com.moneyfarm.data.publicApi.transferisa.TransferIsaTransferDetails;
import com.moneyfarm.domain.entities.transferisa.TransferIsaResponseEntity;
import com.moneyfarm.domain.entities.transferisa.TransferIsaSourceEntity;
import com.moneyfarm.domain.entities.transferisa.TransferIsaTransferDetailsEntity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaMapper.kt */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0007\u001a\f\u0010\u0000\u001a\u00020\u0002*\u00020\u0001H\u0007\u001a\f\u0010\u0000\u001a\u00020\u0003*\u00020\u0004H\u0007\u001a\f\u0010\u0000\u001a\u00020\u0004*\u00020\u0003H\u0007\u001a\f\u0010\u0000\u001a\u00020\u0005*\u00020\u0006H\u0007\u001a\f\u0010\u0000\u001a\u00020\u0006*\u00020\u0005H\u0007\u001a\f\u0010\u0000\u001a\u00020\u0007*\u00020\bH\u0007\u001a\f\u0010\u0000\u001a\u00020\b*\u00020\u0007H\u0007\u001a\f\u0010\u0000\u001a\u00020\t*\u00020\nH\u0007\u001a\f\u0010\u0000\u001a\u00020\n*\u00020\tH\u0007\u001a\f\u0010\u0000\u001a\u00020\u000b*\u00020\fH\u0007\u001a\f\u0010\u0000\u001a\u00020\f*\u00020\u000bH\u0007\u001a\f\u0010\u0000\u001a\u00020\r*\u00020\u000eH\u0007\u001a\f\u0010\u0000\u001a\u00020\u000e*\u00020\rH\u0007¨\u0006\u000f"}, d2 = {"map", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource;", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails;", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity$AccountDetails$Type;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource$AccountDetails$Type;", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$Type;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$Type;", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails$CurrentYearContributionToTransfer;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails$CurrentYearContributionToTransfer;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer$Type;", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails$PreviousYearContributionToTransfer$Type;", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaResponseEntity$Status;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse$Status;", "data_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TransferIsaMapperKt {

    /* compiled from: TransferIsaMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;
        public static final /* synthetic */ int[] $EnumSwitchMapping$6;
        public static final /* synthetic */ int[] $EnumSwitchMapping$7;
        public static final /* synthetic */ int[] $EnumSwitchMapping$8;
        public static final /* synthetic */ int[] $EnumSwitchMapping$9;

        static {
            int[] iArr = new int[TransferIsaSource.AccountDetails.Type.values().length];
            try {
                iArr[TransferIsaSource.AccountDetails.Type.StocksAndShares.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransferIsaSource.AccountDetails.Type.Cash.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TransferIsaSourceEntity.AccountDetails.Type.values().length];
            try {
                iArr2[TransferIsaSourceEntity.AccountDetails.Type.StocksAndShares.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[TransferIsaSourceEntity.AccountDetails.Type.Cash.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[TransferIsaTransferDetails.Type.values().length];
            try {
                iArr3[TransferIsaTransferDetails.Type.Full.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[TransferIsaTransferDetails.Type.Partial.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[TransferIsaTransferDetailsEntity.Type.values().length];
            try {
                iArr4[TransferIsaTransferDetailsEntity.Type.Full.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr4[TransferIsaTransferDetailsEntity.Type.Partial.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[TransferIsaTransferDetails.PartialTransferDetails.CurrentYearContributionToTransfer.values().length];
            try {
                iArr5[TransferIsaTransferDetails.PartialTransferDetails.CurrentYearContributionToTransfer.Total.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr5[TransferIsaTransferDetails.PartialTransferDetails.CurrentYearContributionToTransfer.None.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[TransferIsaTransferDetailsEntity.PartialTransferDetails.CurrentYearContributionToTransfer.values().length];
            try {
                iArr6[TransferIsaTransferDetailsEntity.PartialTransferDetails.CurrentYearContributionToTransfer.Total.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr6[TransferIsaTransferDetailsEntity.PartialTransferDetails.CurrentYearContributionToTransfer.None.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$5 = iArr6;
            int[] iArr7 = new int[TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.values().length];
            try {
                iArr7[TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Total.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr7[TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Partial.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr7[TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$6 = iArr7;
            int[] iArr8 = new int[TransferIsaTransferDetails.PartialTransferDetails.PreviousYearContributionToTransfer.Type.values().length];
            try {
                iArr8[TransferIsaTransferDetails.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Total.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr8[TransferIsaTransferDetails.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Partial.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr8[TransferIsaTransferDetails.PartialTransferDetails.PreviousYearContributionToTransfer.Type.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$7 = iArr8;
            int[] iArr9 = new int[TransferIsaResponse.Status.values().length];
            try {
                iArr9[TransferIsaResponse.Status.Requested.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr9[TransferIsaResponse.Status.AwaitingFunds.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr9[TransferIsaResponse.Status.ProcessingFunds.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr9[TransferIsaResponse.Status.Completed.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr9[TransferIsaResponse.Status.Cancelled.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            $EnumSwitchMapping$8 = iArr9;
            int[] iArr10 = new int[TransferIsaResponseEntity.Status.values().length];
            try {
                iArr10[TransferIsaResponseEntity.Status.Requested.ordinal()] = 1;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr10[TransferIsaResponseEntity.Status.AwaitingFunds.ordinal()] = 2;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr10[TransferIsaResponseEntity.Status.ProcessingFunds.ordinal()] = 3;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr10[TransferIsaResponseEntity.Status.Completed.ordinal()] = 4;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr10[TransferIsaResponseEntity.Status.Cancelled.ordinal()] = 5;
            } catch (NoSuchFieldError unused28) {
            }
            $EnumSwitchMapping$9 = iArr10;
        }
    }

    public static final TransferIsaSourceEntity map(TransferIsaSource transferIsaSource) {
        Intrinsics.checkNotNullParameter(transferIsaSource, "<this>");
        TransferIsaSource.Provider provider = transferIsaSource.getProvider();
        String id = provider != null ? provider.getId() : null;
        TransferIsaSource.Provider provider2 = transferIsaSource.getProvider();
        return new TransferIsaSourceEntity(new TransferIsaSourceEntity.Provider(id, provider2 != null ? provider2.getName() : null), new TransferIsaSourceEntity.AccountDetails(transferIsaSource.getAccountDetails().getAccountIdentifier(), transferIsaSource.getAccountDetails().getCurrentValue(), transferIsaSource.getAccountDetails().getCurrentYearContribution(), map(transferIsaSource.getAccountDetails().getType())));
    }

    public static final TransferIsaSource map(TransferIsaSourceEntity transferIsaSourceEntity) {
        Intrinsics.checkNotNullParameter(transferIsaSourceEntity, "<this>");
        String id = transferIsaSourceEntity.getProvider().getId();
        return new TransferIsaSource(id != null ? new TransferIsaSource.Provider(id, transferIsaSourceEntity.getProvider().getName()) : null, new TransferIsaSource.AccountDetails(transferIsaSourceEntity.getAccountDetails().getAccountIdentifier(), transferIsaSourceEntity.getAccountDetails().getCurrentValue(), transferIsaSourceEntity.getAccountDetails().getCurrentYearContribution(), map(transferIsaSourceEntity.getAccountDetails().getType())));
    }

    public static final TransferIsaTransferDetailsEntity map(TransferIsaTransferDetails transferIsaTransferDetails) {
        Intrinsics.checkNotNullParameter(transferIsaTransferDetails, "<this>");
        TransferIsaTransferDetailsEntity.Type map = map(transferIsaTransferDetails.getType());
        TransferIsaTransferDetails.PartialTransferDetails partialTransferDetails = transferIsaTransferDetails.getPartialTransferDetails();
        return new TransferIsaTransferDetailsEntity(map, partialTransferDetails != null ? new TransferIsaTransferDetailsEntity.PartialTransferDetails(map(partialTransferDetails.getCurrentYearContributionToTransfer()), new TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer(map(partialTransferDetails.getPreviousYearContributionToTransfer().getType()), partialTransferDetails.getPreviousYearContributionToTransfer().getAmount())) : null);
    }

    public static final TransferIsaTransferDetails map(TransferIsaTransferDetailsEntity transferIsaTransferDetailsEntity) {
        Intrinsics.checkNotNullParameter(transferIsaTransferDetailsEntity, "<this>");
        TransferIsaTransferDetails.Type map = map(transferIsaTransferDetailsEntity.getType());
        TransferIsaTransferDetailsEntity.PartialTransferDetails partialTransferDetails = transferIsaTransferDetailsEntity.getPartialTransferDetails();
        return new TransferIsaTransferDetails(map, partialTransferDetails != null ? new TransferIsaTransferDetails.PartialTransferDetails(map(partialTransferDetails.getCurrentYearContributionToTransfer()), new TransferIsaTransferDetails.PartialTransferDetails.PreviousYearContributionToTransfer(map(partialTransferDetails.getPreviousYearContributionToTransfer().getType()), partialTransferDetails.getPreviousYearContributionToTransfer().getAmount())) : null);
    }

    public static final TransferIsaSourceEntity.AccountDetails.Type map(TransferIsaSource.AccountDetails.Type type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            return TransferIsaSourceEntity.AccountDetails.Type.StocksAndShares;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return TransferIsaSourceEntity.AccountDetails.Type.Cash;
    }

    public static final TransferIsaSource.AccountDetails.Type map(TransferIsaSourceEntity.AccountDetails.Type type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$1[type.ordinal()];
        if (i == 1) {
            return TransferIsaSource.AccountDetails.Type.StocksAndShares;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return TransferIsaSource.AccountDetails.Type.Cash;
    }

    public static final TransferIsaTransferDetailsEntity.Type map(TransferIsaTransferDetails.Type type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$2[type.ordinal()];
        if (i == 1) {
            return TransferIsaTransferDetailsEntity.Type.Full;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return TransferIsaTransferDetailsEntity.Type.Partial;
    }

    public static final TransferIsaTransferDetails.Type map(TransferIsaTransferDetailsEntity.Type type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$3[type.ordinal()];
        if (i == 1) {
            return TransferIsaTransferDetails.Type.Full;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return TransferIsaTransferDetails.Type.Partial;
    }

    public static final TransferIsaTransferDetailsEntity.PartialTransferDetails.CurrentYearContributionToTransfer map(TransferIsaTransferDetails.PartialTransferDetails.CurrentYearContributionToTransfer currentYearContributionToTransfer) {
        Intrinsics.checkNotNullParameter(currentYearContributionToTransfer, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$4[currentYearContributionToTransfer.ordinal()];
        if (i == 1) {
            return TransferIsaTransferDetailsEntity.PartialTransferDetails.CurrentYearContributionToTransfer.Total;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return TransferIsaTransferDetailsEntity.PartialTransferDetails.CurrentYearContributionToTransfer.None;
    }

    public static final TransferIsaTransferDetails.PartialTransferDetails.CurrentYearContributionToTransfer map(TransferIsaTransferDetailsEntity.PartialTransferDetails.CurrentYearContributionToTransfer currentYearContributionToTransfer) {
        Intrinsics.checkNotNullParameter(currentYearContributionToTransfer, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$5[currentYearContributionToTransfer.ordinal()];
        if (i == 1) {
            return TransferIsaTransferDetails.PartialTransferDetails.CurrentYearContributionToTransfer.Total;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return TransferIsaTransferDetails.PartialTransferDetails.CurrentYearContributionToTransfer.None;
    }

    public static final TransferIsaTransferDetails.PartialTransferDetails.PreviousYearContributionToTransfer.Type map(TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$6[type.ordinal()];
        if (i == 1) {
            return TransferIsaTransferDetails.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Total;
        }
        if (i == 2) {
            return TransferIsaTransferDetails.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Partial;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return TransferIsaTransferDetails.PartialTransferDetails.PreviousYearContributionToTransfer.Type.None;
    }

    public static final TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type map(TransferIsaTransferDetails.PartialTransferDetails.PreviousYearContributionToTransfer.Type type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$7[type.ordinal()];
        if (i == 1) {
            return TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Total;
        }
        if (i == 2) {
            return TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Partial;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.None;
    }

    public static final TransferIsaResponseEntity.Status map(TransferIsaResponse.Status status) {
        Intrinsics.checkNotNullParameter(status, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$8[status.ordinal()];
        if (i == 1) {
            return TransferIsaResponseEntity.Status.Requested;
        }
        if (i == 2) {
            return TransferIsaResponseEntity.Status.AwaitingFunds;
        }
        if (i == 3) {
            return TransferIsaResponseEntity.Status.ProcessingFunds;
        }
        if (i == 4) {
            return TransferIsaResponseEntity.Status.Completed;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return TransferIsaResponseEntity.Status.Cancelled;
    }

    public static final TransferIsaResponse.Status map(TransferIsaResponseEntity.Status status) {
        Intrinsics.checkNotNullParameter(status, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$9[status.ordinal()];
        if (i == 1) {
            return TransferIsaResponse.Status.Requested;
        }
        if (i == 2) {
            return TransferIsaResponse.Status.AwaitingFunds;
        }
        if (i == 3) {
            return TransferIsaResponse.Status.ProcessingFunds;
        }
        if (i == 4) {
            return TransferIsaResponse.Status.Completed;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return TransferIsaResponse.Status.Cancelled;
    }
}
