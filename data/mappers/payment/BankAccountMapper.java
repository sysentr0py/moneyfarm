package com.moneyfarm.data.mappers.payment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.UnsupportedMapperSideException;
import com.moneyfarm.data.publicApi.payment.Bank;
import com.moneyfarm.data.publicApi.payment.BankAccount;
import com.moneyfarm.domain.entities.payment.BankAccountEntity;
import com.moneyfarm.domain.entities.payment.BankEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BankAccountMapper.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0003\u0018\u0000 \u000b2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0016¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/mappers/payment/BankAccountMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/payment/BankAccount;", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", "", TypedValues.TransitionType.S_TO, "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BankAccountMapper implements Mapper<BankAccount, BankAccountEntity> {
    private static final Companion Companion = new Companion(null);

    /* compiled from: BankAccountMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BankAccount.Status.values().length];
            try {
                iArr[BankAccount.Status.Validated.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BankAccount.Status.Pending.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BankAccount.Status.ActionRequired.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public BankAccountEntity mapFrom(BankAccount from) {
        BankAccountEntity.Status status;
        String m11066toEntity2Q9cVcI;
        Intrinsics.checkNotNullParameter(from, "from");
        String id = from.getId();
        int i = WhenMappings.$EnumSwitchMapping$0[from.getStatus().ordinal()];
        if (i == 1) {
            status = BankAccountEntity.Status.Valid;
        } else if (i == 2) {
            status = BankAccountEntity.Status.WaitingValidation;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            status = BankAccountEntity.Status.ActionRequired;
        }
        BankAccountEntity.Status status2 = status;
        Companion companion = Companion;
        if (companion.isUKBankAccount(from)) {
            Bank bank = from.getBank();
            m11066toEntity2Q9cVcI = bank != null ? companion.m11066toEntity2Q9cVcI(bank) : null;
            String name = from.getName();
            String sortCode = from.getIdentifier().getSortCode();
            if (sortCode == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            String accountNumber = from.getIdentifier().getAccountNumber();
            if (accountNumber != null) {
                return new BankAccountEntity.GBBankAccountEntity(m11066toEntity2Q9cVcI, id, name, status2, sortCode, accountNumber, null);
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        Bank bank2 = from.getBank();
        m11066toEntity2Q9cVcI = bank2 != null ? companion.m11066toEntity2Q9cVcI(bank2) : null;
        String name2 = from.getName();
        String iban = from.getIdentifier().getIban();
        if (iban != null) {
            return new BankAccountEntity.ITBankAccountEntity(m11066toEntity2Q9cVcI, name2, id, status2, iban, null);
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Void mapTo(BankAccountEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new UnsupportedMapperSideException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BankAccountMapper.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u0005*\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\n\u0010\t\u001a\u00020\n*\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/mappers/payment/BankAccountMapper$Companion;", "", "<init>", "()V", "toEntity", "Lcom/moneyfarm/domain/entities/payment/BankEntity;", "Lcom/moneyfarm/data/publicApi/payment/Bank;", "toEntity-2Q9cVcI", "(Lcom/moneyfarm/data/publicApi/payment/Bank;)Ljava/lang/String;", "isUKBankAccount", "", "Lcom/moneyfarm/data/publicApi/payment/BankAccount;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* renamed from: toEntity-2Q9cVcI, reason: not valid java name */
        public final String m11066toEntity2Q9cVcI(Bank toEntity) {
            Intrinsics.checkNotNullParameter(toEntity, "$this$toEntity");
            return BankEntity.m11215constructorimpl(toEntity.getName());
        }

        public final boolean isUKBankAccount(BankAccount bankAccount) {
            Intrinsics.checkNotNullParameter(bankAccount, "<this>");
            return bankAccount.getIdentifier().getSortCode() != null;
        }
    }
}
