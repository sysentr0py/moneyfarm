package com.moneyfarm.data.mappers.product;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InvestmentStyleMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/enum/InvestmentStyle;", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InvestmentStyleMapper implements Mapper<InvestmentStyle, InvestmentStyleEntity> {

    /* compiled from: InvestmentStyleMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[InvestmentStyle.values().length];
            try {
                iArr[InvestmentStyle.Cash.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InvestmentStyle.Classic.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InvestmentStyle.CustomBlend.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InvestmentStyle.ESG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[InvestmentStyle.Thematic.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[InvestmentStyleEntity.values().length];
            try {
                iArr2[InvestmentStyleEntity.Cash.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[InvestmentStyleEntity.Classic.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[InvestmentStyleEntity.CustomBlend.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[InvestmentStyleEntity.ESG.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[InvestmentStyleEntity.Thematic.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[InvestmentStyleEntity.Undefined.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public InvestmentStyleEntity mapFrom(InvestmentStyle from) {
        int i = from == null ? -1 : WhenMappings.$EnumSwitchMapping$0[from.ordinal()];
        if (i == -1) {
            return InvestmentStyleEntity.Undefined;
        }
        if (i == 1) {
            return InvestmentStyleEntity.Cash;
        }
        if (i == 2) {
            return InvestmentStyleEntity.Classic;
        }
        if (i == 3) {
            return InvestmentStyleEntity.CustomBlend;
        }
        if (i == 4) {
            return InvestmentStyleEntity.ESG;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return InvestmentStyleEntity.Thematic;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public InvestmentStyle mapTo(InvestmentStyleEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        switch (WhenMappings.$EnumSwitchMapping$1[to.ordinal()]) {
            case 1:
                return InvestmentStyle.Cash;
            case 2:
                return InvestmentStyle.Classic;
            case 3:
                return InvestmentStyle.CustomBlend;
            case 4:
                return InvestmentStyle.ESG;
            case 5:
                return InvestmentStyle.Thematic;
            case 6:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
