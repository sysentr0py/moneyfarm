package com.moneyfarm.sections.transferin;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.R;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.products.ProductsEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import defpackage.isNotAttached;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TransferPortfolioViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.transferin.TransferPortfolioViewModel$getCells$1", f = "TransferPortfolioViewModel.kt", i = {0, 1, 1}, l = {82, 83}, m = "invokeSuspend", n = {"cells", "cells", "accounts"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes11.dex */
public final class TransferPortfolioViewModel$getCells$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TransferPortfolioViewModel this$0;

    /* compiled from: TransferPortfolioViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProductEntity.values().length];
            try {
                iArr[ProductEntity.IsaCash.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProductEntity.IsaDiscretionary.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProductEntity.JisaDiscretionary.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProductEntity.SIPPDiscretionary.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferPortfolioViewModel$getCells$1(TransferPortfolioViewModel transferPortfolioViewModel, Continuation<? super TransferPortfolioViewModel$getCells$1> continuation) {
        super(2, continuation);
        this.this$0 = transferPortfolioViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransferPortfolioViewModel$getCells$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TransferPortfolioViewModel$getCells$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0077  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        UserDataSource userDataSource;
        List list;
        UserDataSource userDataSource2;
        List list2;
        Either either;
        List<ProductsEntity.Product> emptyList;
        MutableLiveData mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            userDataSource = this.this$0.userDataSource;
            this.L$0 = arrayList;
            this.label = 1;
            Object accounts = userDataSource.getAccounts(this);
            if (accounts != coroutine_suspended) {
                list = arrayList;
                obj = accounts;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) this.L$1;
            list = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
            List list3 = list;
            either = (Either) obj;
            if (!(either instanceof Either.Right)) {
                emptyList = ((ProductsEntity) ((Either.Right) either).getValue()).getProducts();
            } else if (either instanceof Either.Left) {
                emptyList = CollectionsKt.emptyList();
            } else {
                throw new NoWhenBranchMatchedException();
            }
            List<ProductsEntity.Product> list4 = emptyList;
            Sequence mapNotNull = SequencesKt.mapNotNull(SequencesKt.distinctBy(CollectionsKt.asSequence(list4), new Function1() { // from class: com.moneyfarm.sections.transferin.TransferPortfolioViewModel$getCells$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    String id;
                    id = ((ProductsEntity.Product) obj2).getId();
                    return id;
                }
            }), new Function1() { // from class: com.moneyfarm.sections.transferin.TransferPortfolioViewModel$getCells$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    ProductEntity invokeSuspend$lambda$3;
                    invokeSuspend$lambda$3 = TransferPortfolioViewModel$getCells$1.invokeSuspend$lambda$3((ProductsEntity.Product) obj2);
                    return invokeSuspend$lambda$3;
                }
            });
            final TransferPortfolioViewModel transferPortfolioViewModel = this.this$0;
            Sequence filter = SequencesKt.filter(mapNotNull, new Function1() { // from class: com.moneyfarm.sections.transferin.TransferPortfolioViewModel$getCells$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    boolean invokeSuspend$lambda$4;
                    invokeSuspend$lambda$4 = TransferPortfolioViewModel$getCells$1.invokeSuspend$lambda$4(TransferPortfolioViewModel.this, (ProductEntity) obj2);
                    return Boolean.valueOf(invokeSuspend$lambda$4);
                }
            });
            final TransferPortfolioViewModel transferPortfolioViewModel2 = this.this$0;
            Sequence<ProductEntity> sortedWith = SequencesKt.sortedWith(filter, new Comparator() { // from class: com.moneyfarm.sections.transferin.TransferPortfolioViewModel$getCells$1$invokeSuspend$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    List list5;
                    List list6;
                    list5 = TransferPortfolioViewModel.this.enabledSortedProducts;
                    Integer valueOf = Integer.valueOf(list5.indexOf((ProductEntity) t));
                    list6 = TransferPortfolioViewModel.this.enabledSortedProducts;
                    return ComparisonsKt.compareValues(valueOf, Integer.valueOf(list6.indexOf((ProductEntity) t2)));
                }
            });
            TransferPortfolioViewModel transferPortfolioViewModel3 = this.this$0;
            for (ProductEntity productEntity : sortedWith) {
                int i2 = WhenMappings.$EnumSwitchMapping$0[productEntity.ordinal()];
                if (i2 == 1) {
                    TransferPortfolioViewModel.getCells$addCell(transferPortfolioViewModel3, list3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16020getPortfolioTransferIsaCashTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16019getPortfolioTransferIsaCashSubtitleJxLJQgU(), new MfSParam[0]), R.drawable.product_illustration_isa_cash_small, productEntity, list4, list2 != null ? isNotAttached.countFor((List<AccountEntity>) list2, productEntity) : 0);
                } else if (i2 == 2) {
                    TransferPortfolioViewModel.getCells$addCell(transferPortfolioViewModel3, list3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16022getPortfolioTransferIsaTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16021getPortfolioTransferIsaSubtitleJxLJQgU(), new MfSParam[0]), R.drawable.product_illustration_isa_small, productEntity, list4, list2 != null ? isNotAttached.countFor((List<AccountEntity>) list2, productEntity) : 0);
                } else if (i2 == 3) {
                    TransferPortfolioViewModel.getCells$addCell(transferPortfolioViewModel3, list3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16024getPortfolioTransferJisaTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16023getPortfolioTransferJisaSubtitleJxLJQgU(), new MfSParam[0]), R.drawable.product_illustration_jisa_small, productEntity, list4, list2 != null ? isNotAttached.countFor((List<AccountEntity>) list2, productEntity) : 0);
                } else if (i2 == 4) {
                    TransferPortfolioViewModel.getCells$addCell(transferPortfolioViewModel3, list3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16026getPortfolioTransferSippTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16025getPortfolioTransferSippSubtitleJxLJQgU(), new MfSParam[0]), R.drawable.product_illustration_pension_small, productEntity, list4, list2 != null ? isNotAttached.countFor((List<AccountEntity>) list2, productEntity) : 0);
                } else {
                    throw new IllegalStateException("Unhandled product type: " + productEntity);
                }
            }
            mutableLiveData = this.this$0.mLiveData;
            mutableLiveData.postValue(list3);
            return Unit.INSTANCE;
        }
        list = (List) this.L$0;
        ResultKt.throwOnFailure(obj);
        List list5 = (List) ((Either) obj).getOrNull();
        userDataSource2 = this.this$0.userDataSource;
        this.L$0 = list;
        this.L$1 = list5;
        this.label = 2;
        Object availableProducts = userDataSource2.getAvailableProducts(DomainmodelExtensionsKt.getPortfolioApplicationsEnabledProducts(), this);
        if (availableProducts != coroutine_suspended) {
            list2 = list5;
            obj = availableProducts;
            List list32 = list;
            either = (Either) obj;
            if (!(either instanceof Either.Right)) {
            }
            List<ProductsEntity.Product> list42 = emptyList;
            Sequence mapNotNull2 = SequencesKt.mapNotNull(SequencesKt.distinctBy(CollectionsKt.asSequence(list42), new Function1() { // from class: com.moneyfarm.sections.transferin.TransferPortfolioViewModel$getCells$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    String id;
                    id = ((ProductsEntity.Product) obj2).getId();
                    return id;
                }
            }), new Function1() { // from class: com.moneyfarm.sections.transferin.TransferPortfolioViewModel$getCells$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    ProductEntity invokeSuspend$lambda$3;
                    invokeSuspend$lambda$3 = TransferPortfolioViewModel$getCells$1.invokeSuspend$lambda$3((ProductsEntity.Product) obj2);
                    return invokeSuspend$lambda$3;
                }
            });
            final TransferPortfolioViewModel transferPortfolioViewModel4 = this.this$0;
            Sequence filter2 = SequencesKt.filter(mapNotNull2, new Function1() { // from class: com.moneyfarm.sections.transferin.TransferPortfolioViewModel$getCells$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    boolean invokeSuspend$lambda$4;
                    invokeSuspend$lambda$4 = TransferPortfolioViewModel$getCells$1.invokeSuspend$lambda$4(TransferPortfolioViewModel.this, (ProductEntity) obj2);
                    return Boolean.valueOf(invokeSuspend$lambda$4);
                }
            });
            final TransferPortfolioViewModel transferPortfolioViewModel22 = this.this$0;
            Sequence<ProductEntity> sortedWith2 = SequencesKt.sortedWith(filter2, new Comparator() { // from class: com.moneyfarm.sections.transferin.TransferPortfolioViewModel$getCells$1$invokeSuspend$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    List list52;
                    List list6;
                    list52 = TransferPortfolioViewModel.this.enabledSortedProducts;
                    Integer valueOf = Integer.valueOf(list52.indexOf((ProductEntity) t));
                    list6 = TransferPortfolioViewModel.this.enabledSortedProducts;
                    return ComparisonsKt.compareValues(valueOf, Integer.valueOf(list6.indexOf((ProductEntity) t2)));
                }
            });
            TransferPortfolioViewModel transferPortfolioViewModel32 = this.this$0;
            while (r14.hasNext()) {
            }
            mutableLiveData = this.this$0.mLiveData;
            mutableLiveData.postValue(list32);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductEntity invokeSuspend$lambda$3(ProductsEntity.Product product) {
        ProductEntity productEntity;
        String id = product.getId();
        ProductEntity[] values = ProductEntity.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                productEntity = null;
                break;
            }
            productEntity = values[i];
            ProductEntity productEntity2 = productEntity;
            if (id != null && StringsKt.equals(id, productEntity2.getKey(), true)) {
                break;
            }
            i++;
        }
        return productEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$4(TransferPortfolioViewModel transferPortfolioViewModel, ProductEntity productEntity) {
        List list;
        list = transferPortfolioViewModel.enabledSortedProducts;
        return list.contains(productEntity);
    }
}
