package com.moneyfarm.data.mappers.product;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.Product;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/product/ProductMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/Product;", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ProductMapper implements Mapper<Product, ProductEntity> {

    /* compiled from: ProductMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Product.values().length];
            try {
                iArr[Product.GiaAdviceAndExecution.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Product.GiaAdvisory.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Product.GiaDiscretionary.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Product.GiaExecutionOnly.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Product.IsaCash.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Product.IsaDiscretionary.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Product.IsaExecutionOnly.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Product.JisaDiscretionary.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Product.LifeInsuranceDiscretionary.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Product.PipDiscretionary.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Product.SIPPDiscretionary.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Product.SIPPDiscretionaryV2.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[Product.SIPPDiscretionaryV2FAD.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ProductEntity.values().length];
            try {
                iArr2[ProductEntity.GiaAdviceAndExecution.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[ProductEntity.GiaAdvisory.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[ProductEntity.GiaDiscretionary.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[ProductEntity.GiaExecutionOnly.ordinal()] = 4;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[ProductEntity.IsaCash.ordinal()] = 5;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[ProductEntity.IsaDiscretionary.ordinal()] = 6;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[ProductEntity.IsaExecutionOnly.ordinal()] = 7;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[ProductEntity.JisaDiscretionary.ordinal()] = 8;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[ProductEntity.LifeInsuranceDiscretionary.ordinal()] = 9;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[ProductEntity.PipDiscretionary.ordinal()] = 10;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[ProductEntity.SIPPDiscretionary.ordinal()] = 11;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr2[ProductEntity.SIPPDiscretionaryV2.ordinal()] = 12;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr2[ProductEntity.SIPPDiscretionaryV2FAD.ordinal()] = 13;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr2[ProductEntity.Unknown.ordinal()] = 14;
            } catch (NoSuchFieldError unused27) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public ProductEntity mapFrom(Product from) {
        switch (from == null ? -1 : WhenMappings.$EnumSwitchMapping$0[from.ordinal()]) {
            case -1:
                return ProductEntity.Unknown;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return ProductEntity.GiaAdviceAndExecution;
            case 2:
                return ProductEntity.GiaAdvisory;
            case 3:
                return ProductEntity.GiaDiscretionary;
            case 4:
                return ProductEntity.GiaExecutionOnly;
            case 5:
                return ProductEntity.IsaCash;
            case 6:
                return ProductEntity.IsaDiscretionary;
            case 7:
                return ProductEntity.IsaExecutionOnly;
            case 8:
                return ProductEntity.JisaDiscretionary;
            case 9:
                return ProductEntity.LifeInsuranceDiscretionary;
            case 10:
                return ProductEntity.PipDiscretionary;
            case 11:
                return ProductEntity.SIPPDiscretionary;
            case 12:
                return ProductEntity.SIPPDiscretionaryV2;
            case 13:
                return ProductEntity.SIPPDiscretionaryV2FAD;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Product mapTo(ProductEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        switch (WhenMappings.$EnumSwitchMapping$1[to.ordinal()]) {
            case 1:
                return Product.GiaAdviceAndExecution;
            case 2:
                return Product.GiaAdvisory;
            case 3:
                return Product.GiaDiscretionary;
            case 4:
                return Product.GiaExecutionOnly;
            case 5:
                return Product.IsaCash;
            case 6:
                return Product.IsaDiscretionary;
            case 7:
                return Product.IsaExecutionOnly;
            case 8:
                return Product.JisaDiscretionary;
            case 9:
                return Product.LifeInsuranceDiscretionary;
            case 10:
                return Product.PipDiscretionary;
            case 11:
                return Product.SIPPDiscretionary;
            case 12:
                return Product.SIPPDiscretionaryV2;
            case 13:
                return Product.SIPPDiscretionaryV2FAD;
            case 14:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
