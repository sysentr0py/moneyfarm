package com.moneyfarm.sections.blog;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.moneyfarm.data.legacy.BlogArticle;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.prof18.rssparser.RssParser;
import com.prof18.rssparser.model.RssChannel;
import com.prof18.rssparser.model.RssItem;
import com.salesforce.marketingcloud.analytics.stats.b;
import defpackage.getReadableAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BlogViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.blog.BlogViewModel$fetchBlogArticles$1", f = "BlogViewModel.kt", i = {}, l = {b.m}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class BlogViewModel$fetchBlogArticles$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BlogViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlogViewModel$fetchBlogArticles$1(BlogViewModel blogViewModel, Continuation<? super BlogViewModel$fetchBlogArticles$1> continuation) {
        super(2, continuation);
        this.this$0 = blogViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BlogViewModel$fetchBlogArticles$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BlogViewModel$fetchBlogArticles$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        RssParser rssParser;
        MutableLiveData mutableLiveData3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutableLiveData2 = this.this$0.mArticleListLiveData;
                mutableLiveData2.setValue(new LiveDataResult.Loading(true, null, 2, null));
                rssParser = this.this$0.rssParser;
                this.label = 1;
                obj = rssParser.getRssChannel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13093getBlogRssFeedUrlJxLJQgU(), new MfSParam[0]), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            mutableLiveData3 = this.this$0.mArticleListLiveData;
            List<RssItem> items = ((RssChannel) obj).getItems();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                arrayList.add(getReadableAddress.fromArticle(BlogArticle.INSTANCE, (RssItem) it.next()));
            }
            mutableLiveData3.postValue(new LiveDataResult.Success(arrayList));
        } catch (Exception unused) {
            mutableLiveData = this.this$0.mArticleListLiveData;
            mutableLiveData.postValue(new LiveDataResult.Failure(MfErrorEntity.EmptyError.INSTANCE));
        }
        return Unit.INSTANCE;
    }
}
