import { Component } from '@angular/core';
import { bootstrapApplication } from '@angular/platform-browser';
import { FormsModule } from '@angular/forms';
import { JsonPipe } from '@angular/common';

type Row = { id: number|string, label: string, state: string, cents:number, email:string };
type Account = { id:string, role:string, cents:number };

@Component({
  standalone: true, selector: 'harbor-root', imports:[FormsModule,JsonPipe],
  templateUrl:'./panel.html'
})
class ConsoleApp {
  email='ana@lab.test';
  password='harbor-demo';
  token='';
  account?:Account;
  tab='statement';
  from='2026-01-01';
  to='2026-01-31';
  focus='';
  label='ben';
  cents=100;
  reference='run-1';
  rows:Row[]=[];
  result:unknown;
  status='';
  error='';
  actions:Record<string,string[]>={
    payees:['favorite','pay','remove'], cards:['freeze','thaw','charge','close'],
    claims:['amend','submit','withdraw'], pockets:['deposit','withdraw','close'],
    orders:['pause','resume','run','cancel'], invoices:['collect','void']
  };
  tabs=['statement','summary','payments',...Object.keys(this.actions),'staff/wallets'];
  tips:Record<string,string>={
    payees:'Enter a wallet ID. Pay uses the amount below.',
    cards:'Name the card and set a limit of 1–5000 cents.',
    claims:'Use a unique claim reference. Amend replaces the full amount.',
    pockets:'Name the pocket and choose an opening deposit.',
    orders:'Enter a destination wallet and a fixed amount. Run uses the saved amount.',
    invoices:'Enter a reference and amount due. Collect uses the amount below.'
  };

  async request(path:string,method='GET',body?:object) {
    const headers:Record<string,string>={'Content-Type':'application/json'};
    if(this.token) headers['Authorization']='Bearer '+this.token;
    const response=await fetch('/api/'+path,{method,headers,body:body?JSON.stringify(body):undefined});
    const value=await response.json();
    this.status=method+' /api/'+path+' · '+response.status;
    this.result=path==='session' && response.ok ? {role:value.role,type:value.type}:value;
    if(!response.ok) throw Error(value.error || response.statusText);
    return value;
  }
  async attempt(action:()=>Promise<void>) {
    this.error='';
    try { await action(); } catch(e) { this.error=e instanceof Error?e.message:String(e); }
  }
  login() {
    this.attempt(async()=>{
      this.token='';
      this.token=(await this.request('session','POST',{email:this.email,password:this.password})).token;
      this.account=await this.request('me');
      this.select('statement');
    });
  }
  signOut() {
    this.token=''; this.account=undefined; this.rows=[]; this.result=undefined;
    this.status=''; this.error=''; this.focus='';
  }
  select(name:string) {
    this.tab=name; this.focus=''; this.rows=[]; this.result=undefined;
    this.label=['orders','payees','payments'].includes(name)?'ben':'';
    this.reload();
  }
  reload() {
    this.attempt(async()=>{
      this.rows=[];
      if(this.tab==='payments') { this.account=await this.request('me'); return; }
      let path=this.focus?'staff/wallets/'+encodeURIComponent(this.focus)+'/statement':this.tab;
      if(path.endsWith('statement')||path==='summary') path+='?from='+encodeURIComponent(this.from)+'&to='+encodeURIComponent(this.to);
      const data=await this.request(path);
      if(Array.isArray(data)) this.rows=data;
    });
  }
  submit() {
    this.attempt(async()=>{
      const payload=this.tab==='payments'?{to:this.label,cents:this.cents,reference:this.reference}:{label:this.label,cents:this.cents};
      await this.request(this.tab,'POST',payload);
    });
  }
  act(row:Row,action:string) {
    this.attempt(async()=>{
      if(action==='statement'){this.focus=String(row.id);this.reload();return;}
      if(action==='archive'){await this.request('staff/wallets/'+row.id,'DELETE');return;}
      await this.request(this.tab+'/'+row.id+'/'+action+'?cents='+this.cents,'POST');
    });
  }
}
bootstrapApplication(ConsoleApp).catch(console.error);
