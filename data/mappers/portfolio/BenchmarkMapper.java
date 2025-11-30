package com.moneyfarm.data.mappers.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.product.ProductMapper;
import com.moneyfarm.data.publicApi.Benchmark;
import com.moneyfarm.data.publicApi.Product;
import com.moneyfarm.domain.entities.portfolio.BenchmarkEntity;
import com.moneyfarm.domain.entities.portfolio.Currency;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BenchmarkMapper.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u000eJ\u000e\u0010\f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolio/BenchmarkMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/Benchmark;", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkEntity;", "productMapper", "Lcom/moneyfarm/data/mappers/product/ProductMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/product/ProductMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "mapCurrency", "Lcom/moneyfarm/domain/entities/portfolio/Currency;", "Lcom/moneyfarm/data/publicApi/Benchmark$Currency;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BenchmarkMapper implements Mapper<Benchmark, BenchmarkEntity> {
    private final ProductMapper productMapper;

    /* compiled from: BenchmarkMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Benchmark.Currency.values().length];
            try {
                iArr[Benchmark.Currency.EUR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Benchmark.Currency.GBP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Currency.values().length];
            try {
                iArr2[Currency.EUR.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Currency.GBP.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Currency.USD.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Currency.Undefined.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public BenchmarkMapper(ProductMapper productMapper) {
        Intrinsics.checkNotNullParameter(productMapper, "productMapper");
        this.productMapper = productMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public BenchmarkEntity mapFrom(Benchmark from) {
        Intrinsics.checkNotNullParameter(from, "from");
        String code = from.getCode();
        String name = from.getName();
        Currency mapCurrency = mapCurrency(from.getCurrency());
        List<Product> products = from.getProducts();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(products, 10));
        Iterator<T> it = products.iterator();
        while (it.hasNext()) {
            arrayList.add(this.productMapper.mapFrom((Product) it.next()));
        }
        return new BenchmarkEntity(code, name, mapCurrency, arrayList, from.getComparableRiskLevels());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Benchmark mapTo(BenchmarkEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new NotImplementedError("The BenchmarkMapper doesn't support this mapping direction");
    }

    public final Currency mapCurrency(Benchmark.Currency from) {
        Intrinsics.checkNotNullParameter(from, "from");
        int i = WhenMappings.$EnumSwitchMapping$0[from.ordinal()];
        if (i == 1) {
            return Currency.EUR;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return Currency.GBP;
    }

    public final Benchmark.Currency mapCurrency(Currency to) {
        Intrinsics.checkNotNullParameter(to, "to");
        int i = WhenMappings.$EnumSwitchMapping$1[to.ordinal()];
        if (i == 1) {
            return Benchmark.Currency.EUR;
        }
        if (i == 2) {
            return Benchmark.Currency.GBP;
        }
        if (i == 3 || i == 4) {
            throw new IllegalArgumentException("Undefined is not supported for this operation.");
        }
        throw new NoWhenBranchMatchedException();
    }
}
