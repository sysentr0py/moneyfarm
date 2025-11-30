package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BenchmarkEntity.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0003JG\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006!"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/BenchmarkEntity;", "", "code", "", "name", "currency", "Lcom/moneyfarm/domain/entities/portfolio/Currency;", ECommerceParamNames.PRODUCTS, "", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "comparableRiskLevels", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/Currency;Ljava/util/List;Ljava/util/List;)V", "getCode", "()Ljava/lang/String;", "getName", "getCurrency", "()Lcom/moneyfarm/domain/entities/portfolio/Currency;", "getProducts", "()Ljava/util/List;", "getComparableRiskLevels", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class BenchmarkEntity {
    private final String code;
    private final List<Integer> comparableRiskLevels;
    private final Currency currency;
    private final String name;
    private final List<ProductEntity> products;

    public static /* synthetic */ BenchmarkEntity copy$default(BenchmarkEntity benchmarkEntity, String str, String str2, Currency currency, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = benchmarkEntity.code;
        }
        if ((i & 2) != 0) {
            str2 = benchmarkEntity.name;
        }
        if ((i & 4) != 0) {
            currency = benchmarkEntity.currency;
        }
        if ((i & 8) != 0) {
            list = benchmarkEntity.products;
        }
        if ((i & 16) != 0) {
            list2 = benchmarkEntity.comparableRiskLevels;
        }
        List list3 = list2;
        Currency currency2 = currency;
        return benchmarkEntity.copy(str, str2, currency2, list, list3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final Currency getCurrency() {
        return this.currency;
    }

    public final List<ProductEntity> component4() {
        return this.products;
    }

    public final List<Integer> component5() {
        return this.comparableRiskLevels;
    }

    public final BenchmarkEntity copy(String code, String name, Currency currency, List<? extends ProductEntity> products, List<Integer> comparableRiskLevels) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(comparableRiskLevels, "comparableRiskLevels");
        return new BenchmarkEntity(code, name, currency, products, comparableRiskLevels);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BenchmarkEntity)) {
            return false;
        }
        BenchmarkEntity benchmarkEntity = (BenchmarkEntity) other;
        return Intrinsics.areEqual(this.code, benchmarkEntity.code) && Intrinsics.areEqual(this.name, benchmarkEntity.name) && this.currency == benchmarkEntity.currency && Intrinsics.areEqual(this.products, benchmarkEntity.products) && Intrinsics.areEqual(this.comparableRiskLevels, benchmarkEntity.comparableRiskLevels);
    }

    public int hashCode() {
        return (((((((this.code.hashCode() * 31) + this.name.hashCode()) * 31) + this.currency.hashCode()) * 31) + this.products.hashCode()) * 31) + this.comparableRiskLevels.hashCode();
    }

    public String toString() {
        return "BenchmarkEntity(code=" + this.code + ", name=" + this.name + ", currency=" + this.currency + ", products=" + this.products + ", comparableRiskLevels=" + this.comparableRiskLevels + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BenchmarkEntity(String code, String name, Currency currency, List<? extends ProductEntity> products, List<Integer> comparableRiskLevels) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(comparableRiskLevels, "comparableRiskLevels");
        this.code = code;
        this.name = name;
        this.currency = currency;
        this.products = products;
        this.comparableRiskLevels = comparableRiskLevels;
    }

    public final String getCode() {
        return this.code;
    }

    public final List<Integer> getComparableRiskLevels() {
        return this.comparableRiskLevels;
    }

    public final Currency getCurrency() {
        return this.currency;
    }

    public final String getName() {
        return this.name;
    }

    public final List<ProductEntity> getProducts() {
        return this.products;
    }
}
