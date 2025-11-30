package com.moneyfarm.data.mappers.payment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.moneyfarm.data.legacy.SIPPTransferIn;
import com.moneyfarm.data.utils.MfDateUtils;
import com.moneyfarm.domain.entities.payment.TransferEntity;
import com.moneyfarm.domain.entities.payment.TransferInType;
import com.moneyfarm.domain.mapper.Mapper;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: TransferMapper.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0012\u0010\u000b\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/data/mappers/payment/TransferMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/legacy/SIPPTransferIn;", "Lcom/moneyfarm/domain/entities/payment/TransferEntity;", "baseUrl", "", "<init>", "(Ljava/lang/String;)V", "sippTransferBaseUrl", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TransferMapper implements Mapper<SIPPTransferIn, TransferEntity> {
    private final String sippTransferBaseUrl;

    /* compiled from: TransferMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SIPPTransferIn.TransferInStatus.values().length];
            try {
                iArr[SIPPTransferIn.TransferInStatus.AwaitingForm.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SIPPTransferIn.TransferInStatus.InProgress.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SIPPTransferIn.TransferInStatus.Cancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SIPPTransferIn.TransferInStatus.Rejected.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SIPPTransferIn.TransferInStatus.Completed.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SIPPTransferIn.TransferInStatus.NotManaged.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SIPPTransferIn.TransferInStatus.Failed.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SIPPTransferIn.TransferInStatus.OnHold.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[SIPPTransferIn.TransferInStatus.Expired.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SIPPTransferIn.TransferInSource.values().length];
            try {
                iArr2[SIPPTransferIn.TransferInSource.FindCheckTransfer.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[SIPPTransferIn.TransferInSource.Customer.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public TransferMapper(String baseUrl) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        this.sippTransferBaseUrl = baseUrl + "/client/me/documents/sipp/transferIn/file";
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public TransferEntity mapFrom(SIPPTransferIn from) {
        String providerName;
        Long parseServerDateToLong;
        String str;
        TransferEntity.Status status;
        Intrinsics.checkNotNullParameter(from, "from");
        String id = from.getId();
        TransferEntity.TransferInSource transferInSource = null;
        if (id == null || (providerName = from.getProviderName()) == null || (parseServerDateToLong = MfDateUtils.INSTANCE.parseServerDateToLong(from.getRequestDate())) == null) {
            return null;
        }
        long longValue = parseServerDateToLong.longValue();
        Long parseServerDateToLong2 = MfDateUtils.INSTANCE.parseServerDateToLong(from.getExpirationDate());
        if (from.getMethod() == SIPPTransferIn.TransferInMethod.PhysicalSignature) {
            str = this.sippTransferBaseUrl + DomExceptionUtils.SEPARATOR + id;
        } else {
            str = null;
        }
        String pensionReference = from.getPensionReference();
        if (pensionReference == null) {
            pensionReference = "";
        }
        TransferInType transferInType = TransferInType.SIPP;
        BigDecimal transferValue = from.getTransferValue();
        String str2 = pensionReference;
        BigDecimal pensionValue = from.getPensionValue();
        String obj = StringsKt.trim((CharSequence) providerName).toString();
        SIPPTransferIn.TransferInStatus status2 = from.getStatus();
        switch (status2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[status2.ordinal()]) {
            case 1:
                status = TransferEntity.Status.AwaitingForm;
                break;
            case 2:
                status = TransferEntity.Status.Progress;
                break;
            case 3:
                status = TransferEntity.Status.Cancelled;
                break;
            case 4:
                status = TransferEntity.Status.Rejected;
                break;
            case 5:
                status = TransferEntity.Status.Completed;
                break;
            case 6:
                status = TransferEntity.Status.NotManaged;
                break;
            case 7:
                status = TransferEntity.Status.Failed;
                break;
            case 8:
                status = TransferEntity.Status.OnHold;
                break;
            case 9:
                status = TransferEntity.Status.Expired;
                break;
            default:
                status = TransferEntity.Status.NotManaged;
                break;
        }
        SIPPTransferIn.TransferInSource transferInSource2 = from.getTransferInSource();
        int i = transferInSource2 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[transferInSource2.ordinal()];
        if (i != -1) {
            if (i == 1) {
                transferInSource = TransferEntity.TransferInSource.FindCheckTransfer;
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                transferInSource = TransferEntity.TransferInSource.Customer;
            }
        }
        return new TransferEntity(id, str2, transferValue, pensionValue, longValue, parseServerDateToLong2, obj, str, null, status, transferInSource, transferInType, new TransferEntity.Address(from.getProviderFormattedAddressAddressLine1(), from.getProviderFormattedAddressAddressLine2(), from.getProviderFormattedAddressAddressLine3()), from.isCrystallised(), from.getValuationDate(), from.getProviderId(), from.getHasBankruptcyOrder());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public SIPPTransferIn mapTo(TransferEntity to) {
        throw new IllegalStateException("Not supported yet");
    }
}
